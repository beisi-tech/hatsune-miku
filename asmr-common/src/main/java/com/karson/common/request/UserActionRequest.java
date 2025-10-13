package com.karson.common.request;

import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class UserActionRequest {


    private Integer messageId;

    private Integer businessId;

    private String type;

    private String actionType;


}
