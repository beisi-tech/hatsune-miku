package com.karson.front.consumer;
import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.request.UserActionRequest;
import com.karson.service.service.impl.StatisticFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.karson.common.dto.rabbitmq.StatisticMessageDTO;
import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

@Component
public class StatisticConsumer {

    @Autowired
    private StatisticFactory factory;

    @RabbitListener(queues = RabbitConfig.QUEUE_TAG_STAT)
    @DependsOn("rabbitDeclarables")
    public void handleStat(StatisticMessageDTO message) {
        //message 包含 type（play / like）、实体id
        IStatisticService strategy = factory.getStrategy(message.getType());
        strategy.changeCount(message.getMessageId(), message.getBusinessId(), message.getDelta(),message.getEntityType());
    }
}