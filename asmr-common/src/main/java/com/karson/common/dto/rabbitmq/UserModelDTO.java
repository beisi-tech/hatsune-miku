package com.karson.common.dto.rabbitmq;

import com.karson.common.request.UserActionRequest;
import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class UserModelDTO {

    private Integer uid;

    private UserActionRequest userAction;
    /**
     * 行为是否为取消
     */
    private Boolean hasAction;
}
