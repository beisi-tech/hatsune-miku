package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 声音信息
 * @author ZKS
 * @TableName ar_track_info
 */
@TableName(value ="ar_track_info")
@Data
public class TrackInfo implements Serializable {
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 专辑id
     */
    private Integer albumId;

    /**
     * 声音标题
     */
    private String trackTitle;

    /**
     * 声音在专辑中的排序值，从1开始依次递增，值越小排序越前
     */
    private Integer orderNum;

    /**
     * 声音封面图url
     */
    private String coverUrl;

    /**
     * 声音媒体时长，单位秒
     */
    private BigDecimal mediaDuration;
    /**
     * 单曲的完播率
     */
    private BigDecimal completedViewRate;
    /**
     * 声音状态 0501-审核通过 0502"-审核不通过
     */
    private String status;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 
     */
    private Date updatedAt;

    /**
     * 
     */
    private Integer isDeleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}