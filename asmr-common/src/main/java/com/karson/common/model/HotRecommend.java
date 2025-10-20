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
 * 热门推荐表
 * @TableName ar_hot_recommend
 */
@TableName(value ="ar_hot_recommend")
@Data
public class HotRecommend implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 对应业务主键ID，如专辑ID、音频ID
     */
    private Integer messageId;

    /**
     * 热度分值
     */
    private BigDecimal hotScore;

    /**
     * 当前榜单排名
     */
    private Integer rankIndex;

    /**
     * 榜单类型（daily=日榜，weekly=周榜，total=总榜）
     */
    private String term;

    /**
     * 统计日期
     */
    private Date rankDate;

    /**
     * 是否启用 1=启用 0=禁用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}