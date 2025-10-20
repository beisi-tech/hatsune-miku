package com.karson.common.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class WatchLaterRequest {

    private Integer id;

    private Integer uid;
    @NotNull
    private Integer albumId;

}
