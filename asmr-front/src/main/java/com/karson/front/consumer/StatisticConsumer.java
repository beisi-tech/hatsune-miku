package com.karson.front.consumer;
import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.enums.StatisticType;
import com.karson.common.request.UserActionRequest;
import com.karson.service.service.impl.StatisticFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.karson.common.dto.rabbitmq.StatisticMessageDTO;
import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

/**
 *  用户行为统计消费者
 * @author ZKS
 */
@Component
public class StatisticConsumer {

    @Autowired
    private StatisticFactory factory;

    @RabbitListener(queues = RabbitConfig.QUEUE_TAG_STAT)
    @DependsOn("rabbitDeclarables")
    public void handleStat(StatisticMessageDTO message) {
        //message 包含 type(操作类型)、实体id entityType（业务类型）
        IStatisticService strategy = factory.getStrategy(StatisticType.valueOf(message.getType().toUpperCase()));
        strategy.changeCount(message.getMessageId(), message.getBusinessId(), message.getDelta(),message.getEntityType());
    }
}