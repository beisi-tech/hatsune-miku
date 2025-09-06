package com.karson.front.task;

import com.karson.service.service.impl.DislikeStatisticService;
import com.karson.service.service.impl.FavoriteStatisticService;
import com.karson.service.service.impl.LikeStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StatisticFlushTask {

    @Autowired
    private LikeStatisticService likeService;

    @Autowired
    private DislikeStatisticService dislikeService;

    @Autowired
    private FavoriteStatisticService favoriteService;

    // 每 1 分钟批量落库
    @Scheduled(fixedRate = 10000)
    public void flushAll() {
        likeService.flushToDatabase();
        dislikeService.flushToDatabase();
        favoriteService.flushToDatabase();
    }
}