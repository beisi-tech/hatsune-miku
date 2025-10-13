package com.karson.admin.task;

import com.karson.service.service.AlbumInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author ZKS
 *  热度值计算
 */
@Component
@Configuration
public class HotValueCalculationTask {
    @Autowired
    private AlbumInfoService albumInfoService;
    @Scheduled(fixedRate = 600000)
    public void calculateHotValue(){
        try {
            albumInfoService.calculateHotValue();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
