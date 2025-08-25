package com.karson.common.response;

import com.karson.common.enums.AgeRating;
import com.karson.common.model.TagInfo;
import com.karson.common.vo.CircleVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class AlbumResponse {
    @Schema(description="编号")
    private Integer id;
    @Schema(description="标题")
    private String albumTitle;
    @Schema(description="RJ号")
    private String rjCode;
    @Schema(description="年龄分级")
    private AgeRating ageRating;
    @Schema(description = "社群对象")
    private CircleVo circleVo;
    @Schema(description="专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）")
    private String coverUrl;
    @Schema(description = "标签id")
    private List<TagResponse> tags;
    @Schema(description = "作者id")
    private List<AuthorResponse> authorId;
    @Schema(description = "浏览量")
    private Integer views;
    @Schema(description = "订阅量")
    private Integer subscribes;
    @Schema(description = "购买量")
    private Integer buys;
    @Schema(description = "评论数")
    private Integer comments;
    @Schema(description = "创建日期")
    private Date createdAt;
}
