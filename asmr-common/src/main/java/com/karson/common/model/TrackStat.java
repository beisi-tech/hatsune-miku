package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 声音统计
 * @TableName ar_track_stat
 */
@TableName(value ="ar_track_stat")
@Data
public class TrackStat implements Serializable {
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 声音id
     */
    private Integer trackId;

    /**
     * 统计类型：0701-播放量 0702-收藏量 0703-点赞量 0704-评论数
     */
    private String statType;

    /**
     * 统计数目
     */
    private Integer statNum;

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