package com.karson.common.dto.rabbitmq;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
@Data
public class TagStatusMessageDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Integer albumId;
    private Integer tagId;
}
