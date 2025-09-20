package com.karson.service.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.constants.BusinessConstants;
import com.karson.common.constants.Constants;
import com.karson.common.dto.rabbitmq.StatisticMessageDTO;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.ActionCounts;
import com.karson.common.model.UserAction;
import com.karson.common.request.UserActionRequest;
import com.karson.common.util.RedisUtil;
import com.karson.common.vo.ActionStatusVo;
import com.karson.service.service.ActionCountsService;
import com.karson.service.service.UserActionService;
import com.karson.service.dao.UserActionMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Objects;

/**
* @author ZKS
* @description 针对表【ar_user_action(用户行为记录表（点赞/点踩/收藏）)】的数据库操作Service实现
* @createDate 2025-09-04 14:08:51
*/
@Service
public class UserActionServiceImpl extends ServiceImpl<UserActionMapper, UserAction>
    implements UserActionService{
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private ActionCountsService actionCountsService;
    @Override
    public void recordUserAction(UserActionRequest userAction) {
        String redisKey = RedisConfig.COUNT_KEY + userAction.getType() + ":"
                + userAction.getBusinessId() + ":" + userAction.getMessageId();

        String actionType = userAction.getActionType();
        String userSetKey;
        String actionHashKey;
        String oppositeSetKey = null;
        String oppositeHashKey = null;
        Object userId = StpUtil.getLoginId();
        // 根据操作类型设置 Redis key
        switch (actionType) {
            case Constants.ACTION_GREAT -> {
                actionHashKey = RedisConfig.HASH_LIKE_KEY;
                userSetKey = RedisConfig.ALBUM_USER_LIKE;
                oppositeHashKey = RedisConfig.HASH_DISLIKE_KEY;
                oppositeSetKey = RedisConfig.ALBUM_USER_DISLIKE;
            }
            case Constants.ACTION_LESS -> {
                actionHashKey = RedisConfig.HASH_DISLIKE_KEY;
                userSetKey = RedisConfig.ALBUM_USER_DISLIKE;
                oppositeHashKey = RedisConfig.HASH_LIKE_KEY;
                oppositeSetKey = RedisConfig.ALBUM_USER_LIKE;
            }
            case Constants.ACTION_FAV -> {
                actionHashKey = RedisConfig.HASH_FAV_KEY;
                userSetKey = RedisConfig.ALBUM_USER_FAV;
            }
            default -> {
                return; // 未知操作类型直接返回
            }
        }

        boolean hasAction = redisUtil.sIsMember(userSetKey + userId, redisKey);
        boolean hasOpposite = redisUtil.sIsMember(oppositeSetKey + userId, redisKey);

        // 构建消息对象
        StatisticMessageDTO dto = new StatisticMessageDTO();
        dto.setBusinessId(userAction.getBusinessId());
        dto.setMessageId(userAction.getMessageId());
        dto.setEntityType(userAction.getType());

        // 当前操作处理
        if (hasAction) {
            // 已操作 -> 取消
            redisUtil.hincrBy(redisKey, actionHashKey, -1);
            redisUtil.removeMember(userSetKey + userId, redisKey);

            dto.setType(actionHashKey);
            dto.setDelta(-1);
            sendStatisticMessage(dto);
        } else {
            // 新增操作
            redisUtil.hincrBy(redisKey, actionHashKey, 1);
            redisUtil.add(userSetKey + userId, redisKey);

            dto.setType(actionHashKey);
            dto.setDelta(1);
            sendStatisticMessage(dto);

            // 互斥逻辑，仅点赞/点踩
            if (hasOpposite) {
                redisUtil.hincrBy(redisKey, oppositeHashKey, -1);
                redisUtil.removeMember(oppositeSetKey + userId, redisKey);

                dto.setType(oppositeHashKey);
                dto.setDelta(-1);
                sendStatisticMessage(dto);
            }
        }

        // 同步数据库 UserAction （可转用异步落库）TODO
        LambdaQueryWrapper<UserAction> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserAction::getMessageId, userAction.getMessageId())
                .eq(UserAction::getUid, Integer.valueOf(userId.toString()))
                .eq(UserAction::getActionType, actionType);

        UserAction ua = super.getOne(queryWrapper);
        if (ua == null && !hasAction) {
            ua = new UserAction();
            ua.setUid(Integer.valueOf(userId.toString()));
            ua.setMessageId(userAction.getMessageId());
            ua.setActionType(actionType);
            ua.setStatus(Constants.ACTION_ACCEPT);
            super.save(ua);
        } else if (ua != null) {
            ua.setStatus(hasAction ? Constants.ACTION_CANCEL : Constants.ACTION_ACCEPT);
            super.updateById(ua);
        }
    }
    @Override
    public ActionStatusVo getActionStatus(Integer albumId, String type, Integer businessId) {
        String userLikeKey = RedisConfig.ALBUM_USER_LIKE;
        String userDislikeKey = RedisConfig.ALBUM_USER_DISLIKE;
        String userFavKey = RedisConfig.ALBUM_USER_FAV;

        // 计数 key
        String key = RedisConfig.COUNT_KEY + type + ":" + businessId + ":" + albumId;
        Object loginId = StpUtil.getLoginId();

        // 用户行为判断
        boolean alreadyLikeExists = redisUtil.sIsMember(userLikeKey + loginId, key);
        boolean alreadyDislikeExists = redisUtil.sIsMember(userDislikeKey + loginId, key);
        boolean alreadyFavExists = redisUtil.sIsMember(userFavKey + loginId, key);

        // Hash 字段
        String hashLikeKey = RedisConfig.HASH_LIKE_KEY;
        String hashDislikeKey = RedisConfig.HASH_DISLIKE_KEY;
        String hashFavKey = RedisConfig.HASH_FAV_KEY;

        // 计数初始化
        Integer likeCount = 0;
        Integer dislikeCount = 0;
        Integer favCount = 0;

        // 先查 redis
        Map<Object, Object> countMap = redisUtil.hmGetAll(key);
        Object likesObj = countMap.get(hashLikeKey);
        Object disLikesObj = countMap.get(hashDislikeKey);
        Object favObj = countMap.get(hashFavKey);

        if (likesObj != null) {
            likeCount = Integer.parseInt(likesObj.toString());
        }
        if (disLikesObj != null) {
            dislikeCount = Integer.parseInt(disLikesObj.toString());
        }
        if (favObj != null) {
            favCount = Integer.parseInt(favObj.toString());
        }

        // 如果 Redis 没有数据（说明缓存未命中），去 DB 查
        if ((likesObj == null && disLikesObj == null && favObj == null)) {
            LambdaQueryWrapper<ActionCounts> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ActionCounts::getBusinessId, albumId);
            wrapper.eq(ActionCounts::getMessageId, albumId);
            wrapper.eq(ActionCounts::getType, type);
            ActionCounts actionCounts = actionCountsService.getOne(wrapper);

            if (actionCounts != null) {
                likeCount = actionCounts.getLikeCount();
                dislikeCount = actionCounts.getDislikeCount();
                favCount = actionCounts.getFavoriteCount();

                // 回写 redis（避免下次再查 DB）
                redisUtil.hmSet(key, hashLikeKey, likeCount);
                redisUtil.hmSet(key, hashDislikeKey, dislikeCount);
                redisUtil.hmSet(key, hashFavKey, favCount);
            }
        }

        // 封装返回值
        ActionStatusVo actionStatusVo = new ActionStatusVo();
        actionStatusVo.setLiked(alreadyLikeExists);
        actionStatusVo.setDisliked(alreadyDislikeExists);
        actionStatusVo.setFavorited(alreadyFavExists);
        actionStatusVo.setLikeCount(likeCount);
        actionStatusVo.setDislikeCount(dislikeCount);
        actionStatusVo.setFavoriteCount(favCount);

        return actionStatusVo;
    }

    /**
     * 统一发送 RabbitMQ 消息
     */
    private void sendStatisticMessage(StatisticMessageDTO dto) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY_STAT,
                dto);
    }
}




