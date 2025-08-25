package com.karson.common.vo;

import com.karson.common.enums.AgeRating;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.sql.Date;
import java.util.List;

@Data
public class AlbumFromVo {
    @Schema(description="编号")
    private Integer id;
    @Schema(description="标题")
    private String albumTitle;
    @Schema(description="RJ号")
    private String rjCode;
    @Schema(description="年龄分级")
    private AgeRating ageRating;
    @Schema(description="年龄分级")
    private Integer circleId;
    @Schema(description="专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）")
    private String coverUrl;
    @Schema(description="用户id")
    private List<Integer> authorId;
    @Schema(description="标签id列表")
    private List<Integer> tags;
}