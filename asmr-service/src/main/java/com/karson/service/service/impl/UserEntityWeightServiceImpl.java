package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.enums.EntityType;
import com.karson.common.exception.AsmrException;
import com.karson.common.exception.ExceptionCodeEnum;
import com.karson.common.model.BehaviorWeight;
import com.karson.common.model.UserEntityWeight;
import com.karson.common.response.AlbumResponse;
import com.karson.common.response.AuthorResponse;
import com.karson.common.response.TagResponse;
import com.karson.common.util.AsmrUtil;
import com.karson.common.util.RedisUtil;
import com.karson.common.vo.CircleVo;
import com.karson.common.vo.TagVo;
import com.karson.service.dao.AlbumInfoMapper;
import com.karson.service.service.BehaviorWeightService;
import com.karson.service.service.UserEntityWeightService;
import com.karson.service.dao.UserEntityWeightMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_entity_weight(用户权重记录表（用户画像）)】的数据库操作Service实现
* @createDate 2025-09-22 14:16:26
*/
@Service
public class UserEntityWeightServiceImpl extends ServiceImpl<UserEntityWeightMapper, UserEntityWeight>
    implements UserEntityWeightService{
    @Autowired
    private BehaviorWeightService behaviorWeightService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private AlbumInfoMapper albumInfoMapper;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    private static final Integer CACHE_SIZE = 500;
    private static final double LAMBDA = 0.0000001;
    @Override
    public void computedWeight(Integer uid, String actionType, Integer messageId, boolean hasAction) {
        if (uid == null){
            throw new AsmrException(ExceptionCodeEnum.UNAUTHORIZED);
        }
        // 获取操作对应权重值
        BehaviorWeight weightByAction = behaviorWeightService.getBehaviorWeightByAction(actionType);
        if (weightByAction == null){
            return;
        }
        AlbumResponse albumResponse = albumInfoMapper.getAllAlbumInfoById(messageId);
        List<TagVo> tagList = albumResponse.getTags();
        CircleVo circleVo = albumResponse.getCircleVo();
        List<AuthorResponse> authorList = albumResponse.getAuthorId();
        List<Integer> tagIds = tagList.stream().map(TagVo::getId).toList();
        Integer circleId = circleVo.getCircleId();
        List<Integer> authorIds = authorList.stream().map(AuthorResponse::getId).toList();
        double weight = hasAction ? weightByAction.getWeight() * -1 : weightByAction.getWeight();
        List<UserEntityWeight> userEntityWeightList = new ArrayList<>();
        if (!tagList.isEmpty()){
            createWeight(userEntityWeightList, EntityType.TAG,tagIds,weight,uid);
        }
        if (!authorList.isEmpty()){
            createWeight(userEntityWeightList, EntityType.AUTHOR,authorIds,weight,uid);
        }
        if (circleId != null){
            createWeight(userEntityWeightList,EntityType.CIRCLE,List.of(circleId),weight,uid);
        }
        rabbitTemplate.convertAndSend(RabbitConfig.ACTION_EXCHANGE,
                RabbitConfig.ROUTING_KEY_ACTION,
                userEntityWeightList);

    }
    public void createWeight(List<UserEntityWeight> userEntityWeightList, EntityType entityType, List<Integer> entityIds,Double weight,Integer uid) {
        String weightKey = RedisConfig.USER_WEIGHT_KEY + uid + ":" + entityType.getCode();
        entityIds.forEach(id -> {
            long lid = AsmrUtil.generateId(uid, entityType.getCode(), id);
            UserEntityWeight userEntityWeight = updateEntityWeight(lid,weightKey, id, weight, LAMBDA);
            userEntityWeight.setEntityType(entityType.getCode());
            userEntityWeight.setUid(uid);
            userEntityWeight.setId(lid);
            userEntityWeightList.add(userEntityWeight);
        });
    }
    public UserEntityWeight updateEntityWeight(long lid, String key, Integer entityId, double deltaW, double lambda) {
        long now = System.currentTimeMillis();
        String tsKey = key + ":ts";
        // 冷门 hash 缓存
        String coldHashKey = key + ":cold";

        // 1. 尝试从 zset Top 500 获取
        Double oldScore = redisUtil.zScore(key, entityId);
        Long lastUpdate = (Long) redisUtil.hmGet(tsKey, entityId.toString());

        if (oldScore == null || lastUpdate == null) {
            // 2. 冷门 hash 里查
            Object coldCache = redisUtil.hmGet(coldHashKey, entityId.toString());
            if (coldCache != null) {
                oldScore = (Double) coldCache;
                lastUpdate = now;
            } else {
                // 3. 回源 DB
                UserEntityWeight historyWeight = getById(lid);
                oldScore = historyWeight != null ? historyWeight.getWeight() : 0.0;
                lastUpdate = historyWeight != null ? historyWeight.getLastUpdate() : now;
                // 写入冷门 hash，短 TTL 5 分钟
                redisUtil.hmSet(coldHashKey, entityId.toString(), oldScore);
                redisUtil.expire(coldHashKey,600);
            }
        }

        // 4. 衰减计算
        long dt = now - lastUpdate;
        double decayedScore = oldScore * Math.exp(-lambda * dt);
        double newScore = decayedScore + deltaW;

        redisUtil.zAdd(key, entityId, newScore);
        redisUtil.hmSet(tsKey, entityId.toString(), now);
        if (redisUtil.size(key) > CACHE_SIZE) {
            redisUtil.removeRange(key, 0, redisUtil.size(key) - CACHE_SIZE - 1);
        }
        // 6. 返回结果对象
        UserEntityWeight userEntityWeight = new UserEntityWeight();
        userEntityWeight.setWeight(newScore);
        userEntityWeight.setEntityId(entityId);
        userEntityWeight.setLastUpdate(now);
        return userEntityWeight;
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean asyncCache(List<UserEntityWeight> userEntityWeightList) {
        return saveOrUpdateBatch(userEntityWeightList);
    }

}




