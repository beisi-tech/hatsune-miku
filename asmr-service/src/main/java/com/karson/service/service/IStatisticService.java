package com.karson.service.service;

/**
 * @author ZKS
 * 策略接口
 */
public interface IStatisticService {

    void changeCount(Integer messageId, Integer delta, String entityType);

    void flushToDatabase();
}