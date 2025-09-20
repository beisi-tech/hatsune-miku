package com.karson.common.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.karson.common.enums.AgeRating;
import com.karson.common.vo.CircleVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class FavoriteAlbumResponse {
    @Schema(description="收藏内容Id")
    private Integer favoriteRecordId;
    @Schema(description="社群Id")
    private CircleVo circleVo;
    @Schema(description="标题")
    private String albumTitle;
    @Schema(description="RJ号")
    private String rjCode;
    @Schema(description="专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）")
    private String coverUrl;
    @Schema(description="年龄分级")
    private AgeRating ageRating;
    @Schema(description="专辑id")
    private Integer albumId;
    @Schema(description="加入收藏的时间")
    private Date createdAt;
}
