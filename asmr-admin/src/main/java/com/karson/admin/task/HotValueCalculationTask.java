package com.karson.admin.task;

import com.karson.service.service.AlbumInfoService;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author ZKS
 *  热度值计算
 */
@Component
@Log4j2
@Configuration
public class HotValueCalculationTask {
    @Autowired
    private AlbumInfoService albumInfoService;
    @Scheduled(cron = "0 0 * * * ?")
    public void calculateHotValue() {
        long start = System.currentTimeMillis();
        LocalDateTime startTime = LocalDateTime.now();
        log.info("【HotValue定时任务】开始执行：{}", startTime);

        try {
            albumInfoService.calculateHotValue();
            long end = System.currentTimeMillis();
            LocalDateTime endTime = LocalDateTime.now();
            log.info("【HotValue定时任务】执行结束：{}，耗时：{} ms", endTime, (end - start));
        } catch (Exception e) {
            log.error("【HotValue定时任务】执行异常：", e);
        }
    }
}
