package com.karson.front.consumer;

import com.karson.common.config.rabbitmq.RabbitConfig;
import com.karson.common.dto.rabbitmq.TagStatusMessageDTO;
import com.karson.service.service.AlbumTagsService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TagConsumer {
    @Autowired
    private AlbumTagsService albumTagService;


    @RabbitListener(queues = RabbitConfig.QUEUE_TAG_STATUS)
    public void handleStatus(TagStatusMessageDTO message){
        albumTagService.flushTagStatus(message);
    }


}
