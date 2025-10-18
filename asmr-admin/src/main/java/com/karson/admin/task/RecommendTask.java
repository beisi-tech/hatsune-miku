package com.karson.admin.task;

import com.karson.service.dao.UserActionMapper;
import com.karson.service.service.RecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * @author ZKS
 */
@Component
public class RecommendTask {
    @Autowired
    private RecommendService recommendService;

    /**
     * 热门推荐
     */
    @Scheduled(cron = "0 55 23 * * ?")
    public void getHotDayRecommendTask() {
        // 每日23：55 结算
        try {
            recommendService.dailySettlement();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Scheduled(cron = "0 0 0 1 * ?")
    public void getMonthHotRecommendTask() {
        // 每日23：55 结算
        try {
            recommendService.monthSettlement();
        }catch (Exception e) {
            e.printStackTrace();
        }

    }
}
