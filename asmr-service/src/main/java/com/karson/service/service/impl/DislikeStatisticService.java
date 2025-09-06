package com.karson.service.service.impl;

import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.dao.ActionCountsMapper;
import com.karson.service.service.IStatisticService;
import com.karson.service.service.UserActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DislikeStatisticService implements IStatisticService {

    private final Map<StaticMessage, Integer> dislikeMap = new ConcurrentHashMap<>();

    @Autowired
    private ActionCountsMapper actionCountsMapper;
    @Autowired
    private UserActionService userActionService;
    // albumId + tagId 组合 key
    /**
     * 增加或减少点赞数
     *
     * @param messageId  专辑ID
     * @param businessId 标签ID
     * @param delta      正数增加，负数减少
     * @param entityType
     */
    public void changeCount(Integer messageId, Integer businessId, Integer delta, String entityType) {
        StaticMessage key = new StaticMessage(messageId, businessId, entityType);
        dislikeMap.merge(key, delta, Integer::sum);
    }


    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, Integer> entry : dislikeMap.entrySet()) {
            StaticMessage key = entry.getKey();
            actionCountsMapper.incrementDisLikeCount(key.getMessageId(), key.getBusinessId(), entry.getValue(),key.getType());
        }
        dislikeMap.clear();
    }
}