package com.karson.service.service.impl;

import com.karson.common.dto.rabbitmq.StaticMessage;
import com.karson.service.dao.ActionCountsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author ZKS
 */
@Component("pv")
public class PvStatisticService extends AbstractStatisticService {

    @Autowired
    private ActionCountsMapper actionCountsMapper;

    @Override
    protected void flushToDatabase(StaticMessage key, long count) {
        actionCountsMapper.incrementPvCount(
                key.getMessageId(),
                key.getBusinessId(),
                count,
                key.getType()
        );
    }
}