package com.karson.common.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ZKS
 */
@Data
public class CircleVo implements Serializable {
    @Serial
    private static final long serialVersionUID=1L;
    @Schema(description="社群Id")
    private Integer circleId;
    @Schema(description="社群名字")
    private String circleName;
}
