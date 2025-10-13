package com.karson.common.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
/**
 * @author ZKS
 */
@Data
public class TagVo implements Serializable {
    @Serial
    private static final long serialVersionUID=1L;
    @Schema(description="主键，标签的唯一标识符")
    private Integer id;
    @Schema(description="标签名称（字符串，必填）")
    private String name;
}
