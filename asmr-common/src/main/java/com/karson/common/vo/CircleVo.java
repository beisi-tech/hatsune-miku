package com.karson.common.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CircleVo {
    @Schema(description="社群Id")
    private Integer circleId;
    @Schema(description="社群名字")
    private String circleName;
}
