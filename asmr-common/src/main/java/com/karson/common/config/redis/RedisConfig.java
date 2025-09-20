package com.karson.common.config.redis;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.*;

@Configuration
public class RedisConfig {
    public static final String COUNT_KEY = "count:";
    public static final String TAG_COUNT_KEY = "count:tag:";
    public static final String ALBUM_COUNT_KEY = "count:album:";
    public static final String ALBUM_USER_LIKE = "like:user:";
    public static final String ALBUM_USER_DISLIKE = "dislike:user:";
    public static final String ALBUM_USER_FAV = "fav:user:";
    public static final String HASH_LIKE_KEY = "like";
    public static final String HASH_DISLIKE_KEY = "dislike";
    public static final String HASH_FAV_KEY = "fav";
    public static final String ZSET_FAV_KEY = "favorite:";
    public static final String FAV_GLOBAL_SEQ_KEY = "favorite:incr";
    // 过期时间 TTL
    public static final long CACHE_TTL_SECONDS = 3600;   // 缓存过期1小时


    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        // 1. 使用新版推荐的 ObjectMapper 配置
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        // 启用类型信息，避免反序列化时类型丢失
        objectMapper.activateDefaultTyping(
                BasicPolymorphicTypeValidator.builder().allowIfSubType(Object.class).build(),
                ObjectMapper.DefaultTyping.NON_FINAL
        );

        // 2. 传入构造器（推荐方式）
        Jackson2JsonRedisSerializer<Object> jacksonSerializer = new Jackson2JsonRedisSerializer<>(objectMapper, Object.class);

        // 3. 字符串序列化器
        StringRedisSerializer stringSerializer = new StringRedisSerializer();

        // 4. 配置 RedisTemplate 的序列化器
        template.setKeySerializer(stringSerializer);
        template.setHashKeySerializer(stringSerializer);
        template.setValueSerializer(jacksonSerializer);
        template.setHashValueSerializer(jacksonSerializer);

        template.afterPropertiesSet();
        return template;
    }
}

