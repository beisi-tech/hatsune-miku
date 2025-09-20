package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.common.model.ActionCounts;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.dao.ActionCountsMapper;
import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

@Component
public class FavoriteStatisticService  implements IStatisticService {

    @Autowired
    private ActionCountsMapper actionCountsMapper;

    private final ConcurrentHashMap<StaticMessage, LongAdder> favCountMap = new ConcurrentHashMap<>();
    @Override
    public void changeCount(Integer albumId, Integer tagId, Integer delta, String entityType) {
        StaticMessage key = new StaticMessage(albumId, tagId, entityType);

        // 如果 key 不存在就初始化一个 LongAdder
        favCountMap.computeIfAbsent(key, k -> new LongAdder())
                .add(delta);
    }

    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, LongAdder> entry : favCountMap.entrySet()) {
            StaticMessage key = entry.getKey();
            long count = entry.getValue().sum();
            // 把累积的增量写入数据库
            actionCountsMapper.incrementFavCount(
                    key.getMessageId(),
                    key.getBusinessId(),
                    count,
                    key.getType()
            );
        }
        favCountMap.clear(); // 清空内存里的增量
    }

}
