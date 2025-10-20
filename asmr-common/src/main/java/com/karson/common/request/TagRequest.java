package com.karson.common.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
@Data
public class TagRequest {

    @Schema(description="标签id")
    private Integer id;
    @Schema(description="标签名称（字符串，必填）")
    private String name;
    @Schema(description="标签创建时间戳")
    private Date createdat;
    @Schema(description="标签最后更新时间戳")
    private Date updatedat;

}
