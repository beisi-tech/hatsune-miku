package com.karson.service.service;

public interface IStatisticService {
    void changeCount(Integer messageId, Integer businessId, Integer delta, String entityType);

    void flushToDatabase();
}