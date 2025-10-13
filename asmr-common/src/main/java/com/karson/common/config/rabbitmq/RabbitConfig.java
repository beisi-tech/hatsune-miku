package com.karson.common.config.rabbitmq;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ZKS
 */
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

    // --- 默认交换机和队列 ---
    public static final String EXCHANGE = "tag-exchange";
    public static final String ACTION_EXCHANGE = "action-exchange";
    public static final String ACTION_QUEUE = "action-queue";
    public static final String ROUTING_KEY_ACTION = "action";
    public static final String QUEUE_TAG_STAT = "tag-stat-queue";
    public static final String ROUTING_KEY_STAT = "stat";
    public static final String QUEUE_TAG_STATUS = "tag-status-queue";
    public static final String ROUTING_TAG_STATUS = "status";
    public static final String QUEUE_ACTION_RECORD = "action-record";
    public static final String ROUTING_ACTION_RECORD  = "record";

    private List<ExchangeConfig> exchanges;

    /**
     * 动态创建交换机、队列和绑定关系
     */
    @Bean
    public Declarables rabbitDeclarables() {
        List<Declarable> declarables = new ArrayList<>();
        if (exchanges != null) {
            for (ExchangeConfig exchangeConfig : exchanges) {
                Exchange exchange = createExchange(exchangeConfig);
                declarables.add(exchange);

                for (QueueConfig queueConfig : exchangeConfig.getQueues()) {
                    // 创建队列，只有配置了死信时才加参数
                    QueueBuilder builder = QueueBuilder.durable(queueConfig.getName());
                    if (queueConfig.getDlxExchange() != null && queueConfig.getDlxRoutingKey() != null) {
                        builder.withArgument("x-dead-letter-exchange", queueConfig.getDlxExchange());
                        builder.withArgument("x-dead-letter-routing-key", queueConfig.getDlxRoutingKey());
                    }
                    Queue queue = builder.build();
                    declarables.add(queue);

                    // 绑定关系
                    Binding binding = BindingBuilder.bind(queue)
                            .to(exchange)
                            .with(queueConfig.getRoutingKey())
                            .noargs();
                    declarables.add(binding);

                    // 自动创建死信队列和绑定
                    if (queueConfig.getDlxExchange() != null && queueConfig.getDlxRoutingKey() != null) {
                        DirectExchange dlxExchange = new DirectExchange(queueConfig.getDlxExchange());
                        Queue dlxQueue = QueueBuilder.durable(queueConfig.getDlxRoutingKey()).build();
                        Binding dlxBinding = BindingBuilder.bind(dlxQueue)
                                .to(dlxExchange)
                                .with(queueConfig.getDlxRoutingKey());
                        declarables.add(dlxExchange);
                        declarables.add(dlxQueue);
                        declarables.add(dlxBinding);
                    }
                }
            }
        }
        return new Declarables(declarables);
    }
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        // 配置自动重试
        factory.setAdviceChain(RetryInterceptorBuilder.stateless()
                .maxAttempts(3)               // 最大重试 3 次
                .backOffOptions(1000, 2.0, 10000) // 初始延迟1秒，指数退避，最大10秒
                .build());

        return factory;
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

        // 支持死信队列配置
        private String dlxExchange;   // 死信交换机
        private String dlxRoutingKey; // 死信队列名
    }
}
