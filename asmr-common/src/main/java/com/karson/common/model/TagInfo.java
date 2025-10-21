package com.karson.common.model;


import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.karson.common.enums.TagType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ZKS
 */
@Data
@TableName("ar_tag_info")
public class TagInfo {
    @Schema(description="主键，标签的唯一标识符")
    @TableId(type = IdType.AUTO)
    private Integer id;
    @Schema(description="标签名称（字符串，必填）")
    private String name;
    @Schema(description="该标签含有内容数")
    private Integer num;
    @Schema(description="标签创建时间戳")
    private Date createdAt;
    @Schema(description="标签最后更新时间戳")
    private Date updatedAt;
}
