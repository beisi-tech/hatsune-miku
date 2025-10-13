package com.karson.service.service.impl;

import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.service.dao.ActionCountsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author ZKS
 */
@Component("play")
public class PlayStatisticService extends AbstractStatisticService{
    @Autowired
    private ActionCountsMapper actionCountsMapper;

    @Override
    protected void flushToDatabase(StaticMessage key, long count) {
        actionCountsMapper.incrementPlayCount(
                key.getMessageId(),
                key.getBusinessId(),
                count,
                key.getType()
        );
    }
}
