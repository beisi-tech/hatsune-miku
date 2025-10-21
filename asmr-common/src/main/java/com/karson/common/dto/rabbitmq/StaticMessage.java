package com.karson.common.dto.rabbitmq;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StaticMessage {

    private Integer messageId;

    private String type;
}
