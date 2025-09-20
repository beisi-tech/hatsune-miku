package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.common.model.ActionCounts;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.dao.ActionCountsMapper;
import com.karson.service.service.IStatisticService;
import com.karson.service.service.UserActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

@Component
public class DislikeStatisticService implements IStatisticService {


    private final ConcurrentHashMap<StaticMessage, LongAdder> dislikeCountMap = new ConcurrentHashMap<>();

    @Autowired
    private ActionCountsMapper actionCountsMapper;
    // albumId + tagId 组合 key
    /**
     * 增加或减少点赞数
     *
     * @param messageId  实体id
     * @param businessId 业务id
     * @param delta      正数增加，负数减少
     * @param entityType 业务类型
     */

    @Override
    public void changeCount(Integer messageId, Integer businessId, Integer delta, String entityType) {
        StaticMessage key = new StaticMessage(messageId, businessId, entityType);
        // 如果 key 不存在就初始化一个 LongAdder
        dislikeCountMap.computeIfAbsent(key, k -> new LongAdder())
                .add(delta);
    }

    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, LongAdder> entry : dislikeCountMap.entrySet()) {
            StaticMessage key = entry.getKey();
            long count = entry.getValue().sum();
            // 把累积的增量写入数据库 如果当前没有改记录则会往数据库新增记录并写入增量数据
            actionCountsMapper.incrementDisLikeCount(
                    key.getMessageId(),
                    key.getBusinessId(),
                    count,
                    key.getType()
            );
        }
        dislikeCountMap.clear(); // 清空内存里的增量
    }

}