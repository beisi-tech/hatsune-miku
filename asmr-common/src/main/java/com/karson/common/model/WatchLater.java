package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName ar_watch_later
 */
@TableName(value ="ar_watch_later")
@Data
public class WatchLater implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 
     */
    private Integer userId;

    /**
     * 
     */
    private Integer albumId;

    /**
     * 
     */
    private Date createdAt;

    /**
     * 
     */
    private Integer watched;

    /**
     * 
     */
    private Date watchedAt;

    /**
     * 是否真个作品播完
     */
    private Integer isPlayThrough;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}