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
 * 实体聚合计数表（点赞/点踩/收藏）
 * @TableName ar_action_counts
 */
@TableName(value ="ar_action_counts")
@Data
public class ActionCounts implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 业务ID，用于区分不同业务下的子业务场景
     */
    @TableField("business_id")
    private Integer businessId;
    /**
     * 实体id，用于区分不同业务场景
     */
    @TableField("message_id")
    private Integer messageId;


    private String type;
    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 点踩数
     */
    private Integer dislikeCount;

    /**
     * 收藏数
     */
    private Integer favoriteCount;
    /**
     * 点击量
     */
    private Integer clickCount;
    /**
     * 播放量
     */
    private Integer playCount;
    /**
     * 完播率
     */
    private BigDecimal completeRate;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}