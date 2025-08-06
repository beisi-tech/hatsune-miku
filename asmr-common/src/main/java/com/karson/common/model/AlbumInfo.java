package com.karson.common.model;


import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.karson.common.enums.AgeRating;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * 专辑信息
 * @TableName ar_album_info
 */
@TableName(value ="ar_album_info")
@Data
public class AlbumInfo {
    @Schema(description="编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @Schema(description="社群Id")
    private Integer circleId;
    @Schema(description="标题")
    private String albumTitle;
    @Schema(description="RJ号")
    private String rjCode;
    @Schema(description="专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）")
    private String coverUrl;
    @Schema(description="年龄分级")
    private AgeRating ageRating;
    @Schema(description="专辑评分")
    private BigDecimal qualityScore;
    @Schema(description="创建时间")
    private Date createdAt;
    @Schema(description="")
    private Date updatedAt;
}
