package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户权重记录表（用户画像）
 * @author ZKS
 * @TableName ar_user_entity_weight
 */
@TableName(value ="ar_user_entity_weight")
@Data
public class UserEntityWeight implements Serializable {
    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 用户id
     */
    private Integer uid;

    /**
     * 维度类型：1=标签, 2=作者, 3=社团
     */
    private Integer entityType;

    /**
     * 实体主键id
     */
    private Integer entityId;

    /**
     * 累计权重
     */
    private double weight;
    /**
     * 最后更新时间戳
     */
    private Long lastUpdate;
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