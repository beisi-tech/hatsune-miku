package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @TableName ar_track_rate
 */
@TableName(value ="ar_track_rate")
@Data
public class TrackRate implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 
     */
    private Integer trackId;

    /**
     * 
     */
    private String mediaType;

    /**
     * 
     */
    private String mediaUrl;

    private String mediaFileName;

    private String mediaFileId;

    /**
     * 
     */
    private Long mediaSize;

    /**
     * 
     */
    private Date createdAt;

    /**
     * 
     */
    private Date updatedAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}