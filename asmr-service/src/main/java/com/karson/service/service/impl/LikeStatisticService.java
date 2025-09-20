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

// 3. 点赞统计策略
@Component
public class LikeStatisticService  implements IStatisticService {

    private final ConcurrentHashMap<StaticMessage, LongAdder> likeCountMap = new ConcurrentHashMap<>();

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
// 用 LongAdder 来存储计数

    @Override
    public void changeCount(Integer albumId, Integer tagId, Integer delta, String entityType) {
        StaticMessage key = new StaticMessage(albumId, tagId, entityType);

        // 如果 key 不存在就初始化一个 LongAdder
        likeCountMap.computeIfAbsent(key, k -> new LongAdder())
                .add(delta);
    }

    @Override
    public void flushToDatabase() {
        for (Map.Entry<StaticMessage, LongAdder> entry : likeCountMap.entrySet()) {
            StaticMessage key = entry.getKey();
            long count = entry.getValue().sum();
            // 把累积的增量写入数据库
            actionCountsMapper.incrementLikeCount(
                    key.getMessageId(),
                    key.getBusinessId(),
                    count,
                    key.getType()
            );
        }
        likeCountMap.clear(); // 清空内存里的增量
    }
}