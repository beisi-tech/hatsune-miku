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
    @Autowired
    private UserActionMapper userActionMapper;

    /**
     * 个性化推荐
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void executeRecommendTask() {
        System.out.println("开始执行推荐任务：" + java.time.LocalDateTime.now());
        // TODO: 调用你的推荐逻辑
        // 获取近期有活动的用户
       List<Integer> userIds = userActionMapper.getActiveUser();
       recommendService.getRecommendList(userIds);
       System.out.println("结束时间：" + java.time.LocalDateTime.now());
    }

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
