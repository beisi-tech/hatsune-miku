package com.karson.common.dto.rabbitmq;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ZKS
 */
@Data
public class StatisticMessageDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String type;
    private Integer messageId;
    private Integer businessId;
    private String entityType;
    private Integer delta;
}
