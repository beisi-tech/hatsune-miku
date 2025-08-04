package com.karson.common.model;


import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("ar_track_info")
public class TrackInfo {
    @Schema(description="ID")
    private Long id;
    @Schema(description="专辑id")
    private Long albumId;
    @Schema(description="声音标题")
    private String trackTitle;
    @Schema(description="声音在专辑中的排序值，从1开始依次递增，值越小排序越前")
    private Integer orderNum;
    @Schema(description="声音简介")
    private String trackIntro;
    @Schema(description="声音封面图url")
    private String coverUrl;
    @Schema(description="声音媒体时长，单位秒")
    private BigDecimal mediaDuration;
    @Schema(description="媒体文件的唯一标识")
    private String mediaFileId;
    @Schema(description="媒体播放地址")
    private String mediaUrl;
    @Schema(description="音频文件大小，单位字节")
    private Long mediaSize;
    @Schema(description="声音媒体类型")
    private String mediaType;
    @Schema(description="声音状态 0501-审核通过 0502-审核不通过")
    private String status;
    @Schema(description="创建时间")
    private Date createdat;
    @Schema(description="")
    private Date updatedat;
}
