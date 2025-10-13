package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @author ZKS
 * @TableName ar_user_track_playback
 */
@TableName(value ="ar_user_track_playback")
@Data
public class UserTrackPlayback implements Serializable {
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
    private Integer trackId;

    /**
     * 播放比例
     */
    private BigDecimal completeRate;
    /**
     * 播放时长
     */
    private Integer playTime;
    /**
     * 是否完播
     */
    private Integer isCompleted;

    /**
     * 
     */
    private Date createdAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}