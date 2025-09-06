package com.karson.service.service.impl;

import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.dao.ActionCountsMapper;
import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FavoriteStatisticService  implements IStatisticService {
    private final Map<StaticMessage, Integer> favCountMap = new ConcurrentHashMap<>();

    @Autowired
    private ActionCountsMapper actionCountsMapper;
    @Override
    public void changeCount(Integer albumId, Integer tagId, Integer delta, String entityType) {
        StaticMessage message = new StaticMessage(albumId, tagId,entityType);
        favCountMap.merge(message, delta, Integer::sum);
    }

    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, Integer> entry : favCountMap.entrySet()) {
            StaticMessage key = entry.getKey();
            actionCountsMapper.incrementFavCount(key.getMessageId(), key.getBusinessId(), entry.getValue(),key.getType());
        }
        favCountMap.clear();
    }
}
