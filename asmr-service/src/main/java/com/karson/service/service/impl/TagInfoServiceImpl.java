package com.karson.service.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.constants.BusinessConstants;
import com.karson.common.constants.Constants;
import com.karson.common.dto.rabbitmq.StatisticMessageDTO;
import com.karson.common.dto.rabbitmq.TagStatusMessageDTO;
import com.karson.common.model.*;
import com.karson.common.request.TagRequest;
import com.karson.common.response.TagResponse;
import com.karson.common.util.RedisUtil;
import com.karson.service.dao.TagInfoMapper;
import com.karson.service.service.ActionCountsService;
import com.karson.service.service.AlbumTagsService;
import com.karson.service.service.TagInfoService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class TagInfoServiceImpl extends ServiceImpl<TagInfoMapper, TagInfo> implements TagInfoService {
    @Autowired
    private TagInfoMapper tagInfoMapper;
    @Autowired
    private AlbumTagsService albumTagsService;
    @Autowired
    private ActionCountsService actionCountsService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Override
    public IPage<TagResponse> pageList(IPage<TagResponse> tagInfoIPage) {
        return tagInfoMapper.pageList(tagInfoIPage);
    }

    @Override
    public boolean update(TagRequest request) {
        try {
            TagInfo tagInfo = new TagInfo();
            BeanUtils.copyProperties(request, tagInfo);
            updateById(tagInfo);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    @Override
    public TagResponse getTagStat(Integer albumId, Integer tagId) {
        TagInfo tagInfo = super.getById(tagId);
        if (tagInfo == null) {
            return null;
        }
        TagResponse tagResponse = BeanUtil.copyProperties(tagInfo, TagResponse.class);
        String key = RedisConfig.TAG_COUNT_KEY +  tagId + ":" + albumId;
        String hashLikeKey = RedisConfig.HASH_LIKE_KEY;
        String hashDislikeKey = RedisConfig.HASH_DISLIKE_KEY;

        // 如果有key存在就说明有人点赞过，没有直接返回0
        Map<Object, Object> countMap  = redisUtil.hmGetAll(key);
        Integer likes;
        Integer disLikes;

        Object likesObj = countMap.get(hashLikeKey);
        Object disLikesObj = countMap.get(hashDislikeKey);

        if (likesObj == null || disLikesObj == null) {
            // 说明缓存没命中，从数据库查询
            LambdaQueryWrapper<ActionCounts> actionCountWrapper = new LambdaQueryWrapper<>();
            actionCountWrapper.eq(ActionCounts::getMessageId,albumId);
            actionCountWrapper.eq(ActionCounts::getBusinessId,tagId);
            ActionCounts dbCounts = actionCountsService.getOne(actionCountWrapper);
            if (dbCounts != null) {
                likes = dbCounts.getLikeCount();
                disLikes = dbCounts.getDislikeCount();
                if (likesObj == null){
                    redisUtil.hmSet(key,hashLikeKey,likes);
                }else {
                    redisUtil.hmSet(key,hashDislikeKey,disLikes);
                }
            } else {
                likes = 0;
                disLikes = 0;
                ActionCounts actionCounts = new ActionCounts();
                actionCounts.setMessageId(albumId);
                actionCounts.setBusinessId(tagId);
                actionCounts.setLikeCount(likes);
                actionCounts.setDislikeCount(disLikes);
                actionCounts.setFavoriteCount(0);
                actionCountsService.save(actionCounts);
                // 种回redis
                redisUtil.hmSet(key,hashLikeKey,likes);
                redisUtil.hmSet(key,hashDislikeKey,disLikes);
            }
        } else {
            likes = Integer.parseInt(likesObj.toString());
            disLikes = Integer.parseInt(disLikesObj.toString());
        }
        tagResponse.setTagGreat(likes);
        tagResponse.setTagLess(disLikes);
        // 判断是否点赞或踩
        Object userId = StpUtil.getLoginId();
        boolean liked = redisUtil.sIsMember(RedisConfig.ALBUM_USER_LIKE + userId, key);
        boolean disLiked = redisUtil.sIsMember(RedisConfig.ALBUM_USER_DISLIKE + userId, key);
        tagResponse.setIsLike(liked);
        tagResponse.setIsDisLike(disLiked);
        return tagResponse;
    }

    @Override
    public void changeTagStat(Integer albumId, Integer tagId, String type) {
        Object userId = StpUtil.getLoginId();
        handleLikeDislike(userId, albumId, tagId, type);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addTag(Integer albumId, Integer tagId) {
        TagInfo tagInfo = getById(tagId);
        if (tagInfo == null) {
            // 没有该标签
            return false;
        }
        // 判断该专辑已有该标签 （不重复添加）
        LambdaQueryWrapper<ArAlbumTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArAlbumTag::getAlbumId, albumId);
        queryWrapper.eq(ArAlbumTag::getTagId, tagId);
        long count = albumTagsService.count(queryWrapper);
        if (count > 0) {
            // 已有该标签， 不进行添加 改为点赞
            changeTagStat(albumId,tagId,Constants.ACTION_GREAT);
            return true;
        }
        // 执行数据更新保存操作
        LambdaUpdateWrapper<TagInfo> update = new LambdaUpdateWrapper<>();
        update.eq(TagInfo::getId, tagId);
        update.set(TagInfo::getNum,tagInfo.getNum()+1);
        update(update);
        ArAlbumTag arAlbumTag = new ArAlbumTag();
        arAlbumTag.setAlbumId(albumId);
        arAlbumTag.setTagId(tagId);
        arAlbumTag.setStatus(Constants.TAG_LOW_ORIGINALITY);
        albumTagsService.save(arAlbumTag);
        ActionCounts actionCounts = new ActionCounts();
        actionCounts.setMessageId(albumId);
        actionCounts.setBusinessId(tagId);
        actionCounts.setFavoriteCount(0);
        actionCounts.setDislikeCount(0);
        actionCounts.setLikeCount(0);
        return actionCountsService.save(actionCounts);
    }

    @Override
    public void flushStatus() {
        LambdaQueryWrapper<ArAlbumTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArAlbumTag::getStatus ,Constants.TAG_LOW_ORIGINALITY);
        // 找到所有未决策的标签

        List<ArAlbumTag> list = albumTagsService.list(queryWrapper);
        list.forEach(albumTag -> {
            TagStatusMessageDTO tagStatusMessageDTO = new TagStatusMessageDTO();
            tagStatusMessageDTO.setTagId(albumTag.getTagId());
            tagStatusMessageDTO.setAlbumId(albumTag.getAlbumId());
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE,
                    RabbitConfig.ROUTING_TAG_STATUS,
                   tagStatusMessageDTO);
        });
    }

    /**
     * 通用点赞/点踩方法
     */
    private void handleLikeDislike(Object userId, Integer albumId, Integer tagId, String type) {
        // 构建 Redis Key
        String redisKey = RedisConfig.TAG_COUNT_KEY + tagId + ":" + albumId;
        String userSetKey;
        String oppositeSetKey;
        String actionType;
        String oppositeType;

        if (Objects.equals(type, Constants.ACTION_GREAT)) {
            actionType = RedisConfig.HASH_LIKE_KEY;
            oppositeType = RedisConfig.HASH_DISLIKE_KEY;
            userSetKey = RedisConfig.ALBUM_USER_LIKE;
            oppositeSetKey = RedisConfig.ALBUM_USER_DISLIKE;
        } else {
            actionType = RedisConfig.HASH_DISLIKE_KEY;
            oppositeType = RedisConfig.HASH_LIKE_KEY;
            userSetKey = RedisConfig.ALBUM_USER_DISLIKE;
            oppositeSetKey = RedisConfig.ALBUM_USER_LIKE;
        }
        // 判读是否已操作
        boolean hasAction = redisUtil.sIsMember(userSetKey + userId, redisKey);
        // 判断是否需要互斥操作
        boolean hasOpposite = redisUtil.sIsMember(oppositeSetKey + userId, redisKey);

        StatisticMessageDTO dto = new StatisticMessageDTO();
        dto.setBusinessId(tagId);
        dto.setMessageId(albumId);
        dto.setEntityType(BusinessConstants.BUSINESS_TAG);

        // 当前操作
        if (hasAction) {
            // 已操作 -> 取消
            redisUtil.hincrBy(redisKey, actionType, -1);
            redisUtil.removeMember(userSetKey + userId, redisKey);

            dto.setType(actionType);
            dto.setDelta(-1);
            sendStatisticMessage(dto);
        } else {
            // 未操作 -> 新增
            redisUtil.hincrBy(redisKey, actionType, 1);
            redisUtil.add(userSetKey + userId, redisKey);

            dto.setType(actionType);
            dto.setDelta(1);
            sendStatisticMessage(dto);

            // 处理互斥操作
            if (hasOpposite) {
                redisUtil.hincrBy(redisKey, oppositeType, -1);
                redisUtil.removeMember(oppositeSetKey + userId, redisKey);

                dto.setType(oppositeType);
                dto.setDelta(-1);
                sendStatisticMessage(dto);
            }
        }
        TagStatusMessageDTO tagStatusMessageDTO = new TagStatusMessageDTO();
        tagStatusMessageDTO.setTagId(tagId);
        tagStatusMessageDTO.setAlbumId(albumId);
        // 数量发生修改，发异步消息 刷新满足条件的标签
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_TAG_STATUS,
                tagStatusMessageDTO);
    }

    /**
     * 统一发送 RabbitMQ 消息
     */
    private void sendStatisticMessage(StatisticMessageDTO dto) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY_STAT,
                dto);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveTag(TagInfo request) {
        return super.save(request);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean removeTag(Integer id) {
        // 删除专辑-标签关联数据
        LambdaQueryWrapper<ArAlbumTag> arAlbumTagQueryWrapper = new LambdaQueryWrapper<>();
        arAlbumTagQueryWrapper.eq(ArAlbumTag::getTagId, id);
        long count = albumTagsService.count(arAlbumTagQueryWrapper);
        if (count > 0) {
            albumTagsService.remove(arAlbumTagQueryWrapper); // 这个方法如果出错会抛异常
        }
        // 删除所有与该标签有关的数据
        LambdaQueryWrapper<ActionCounts> actionCountsLambdaQueryWrapper = new LambdaQueryWrapper<>();
        actionCountsLambdaQueryWrapper.eq(ActionCounts::getBusinessId, id);
        long tagFlag = actionCountsService.count(actionCountsLambdaQueryWrapper);
        if (tagFlag > 0) {
            actionCountsService.remove(actionCountsLambdaQueryWrapper);
        }
        // 最后删除主表数据
        // 这个方法如果出错会抛异常
        return super.removeById(id);
    }


}
