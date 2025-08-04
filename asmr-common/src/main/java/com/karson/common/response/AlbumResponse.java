package com.karson.common.response;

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
    @Schema(description="专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）")
    private String coverUrl;
    @Schema(description = "浏览量")
    private Integer views;
    @Schema(description = "创建日期")
    private Date createdat;
}
