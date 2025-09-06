package com.karson.common.config.rabbitmq;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.amqp.core.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
@Setter
@Getter
@Configuration
@ConditionalOnProperty(
        name = "app.rabbit.enabled",
        havingValue = "true",
        matchIfMissing = false
)
@ConfigurationProperties(prefix = "app.rabbit")
public class RabbitConfig {

    public static final String EXCHANGE = "tag-exchange";

    public static final String QUEUE_TAG_STAT = "tag-stat-queue";

    public static final String ROUTING_KEY_STAT = "stat";

    public static final String QUEUE_TAG_STATUS = "tag-status-queue";

    public static final String ROUTING_TAG_STATUS = "status";

    public static final String QUEUE_ACTION_RECORD = "action-record";

    public static final String ROUTING_ACTION_RECORD  = "record";



    private List<ExchangeConfig> exchanges;

    @Bean
    public Declarables rabbitDeclarables() {
        List<Declarable> declarables = new ArrayList<>();
        for (ExchangeConfig exchangeConfig : exchanges) {
            Exchange exchange = createExchange(exchangeConfig);
            declarables.add(exchange);
            for (QueueConfig queueConfig : exchangeConfig.getQueues()) {
                Queue queue = new Queue(queueConfig.getName(), true, false, false);
                declarables.add(queue);
                Binding binding = BindingBuilder.bind(queue)
                        .to(exchange)
                        .with(queueConfig.getRoutingKey())
                        .noargs();
                declarables.add(binding);
            }
        }
        return new Declarables(declarables);
    }

    private Exchange createExchange(ExchangeConfig config) {
        return switch (config.getType()) {
            case "direct" -> new DirectExchange(config.getName());
            case "topic" -> new TopicExchange(config.getName());
            case "fanout" -> new FanoutExchange(config.getName());
            default -> throw new IllegalArgumentException("Unsupported exchange type: " + config.getType());
        };
    }

    // --- 配置类 ---
    @Data
    public static class ExchangeConfig {
        private String name;
        private String type; // direct/topic/fanout
        private List<QueueConfig> queues;
    }

    @Data
    public static class QueueConfig {
        private String name;
        private String routingKey;
    }

}