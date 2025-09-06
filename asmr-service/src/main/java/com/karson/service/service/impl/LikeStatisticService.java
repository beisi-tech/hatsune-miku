package com.karson.service.service.impl;

import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.dao.ActionCountsMapper;
import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// 3. 点赞统计策略
@Component
public class LikeStatisticService  implements IStatisticService {

    private final Map<StaticMessage, Integer> likeCountMap = new ConcurrentHashMap<>();

    @Autowired
    private ActionCountsMapper actionCountsMapper;

    // albumId + tagId 组合 key
    /**
     * 增加或减少点赞数
     *
     * @param albumId    专辑ID
     * @param tagId      标签ID
     * @param delta      正数增加，负数减少
     * @param entityType
     */
    public void changeCount(Integer albumId, Integer tagId, Integer delta, String entityType) {
        StaticMessage key = new StaticMessage(albumId, tagId,entityType);
        likeCountMap.merge(key, delta, Integer::sum);
    }

    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, Integer> entry : likeCountMap.entrySet()) {
            StaticMessage key = entry.getKey();
            actionCountsMapper.incrementLikeCount(key.getMessageId(), key.getBusinessId(), entry.getValue(), key.getType());
        }
        likeCountMap.clear();
    }
}