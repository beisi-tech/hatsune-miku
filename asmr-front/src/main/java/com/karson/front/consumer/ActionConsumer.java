package com.karson.front.consumer;

import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.dto.rabbitmq.StatisticMessageDTO;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.UserEntityWeight;
import com.karson.service.service.IStatisticService;
import com.karson.service.service.UserEntityWeightService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author ZKS
 */
@Component
public class ActionConsumer {
    @Autowired
    private UserEntityWeightService userEntityWeightService;

    @RabbitListener(queues = RabbitConfig.ACTION_QUEUE)
    public void recordUserProfile(List<UserEntityWeight> userEntityWeights) {
        try {
            Boolean success = userEntityWeightService.asyncCache(userEntityWeights);
            if (!success) {
                throw new AsmrException("批量更新用户权重失败");
            }
        } catch (Exception e) {
            System.err.println("消费失败：" + e.getMessage());
            throw e;
        }
    }
}
