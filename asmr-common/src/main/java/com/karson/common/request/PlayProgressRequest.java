package com.karson.common.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class PlayProgressRequest {
    @NotNull
    private Integer trackId;
    private Integer currentTime;
    private Integer duration;
}