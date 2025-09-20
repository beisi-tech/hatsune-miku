package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 社群信息表
 * @TableName ar_circles_info
 */
@TableName(value ="ar_circles_info")
@Data
public class CirclesInfo implements Serializable {
    /**
     * 社群ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 社群名称
     */
    private String circleName;

    /**
     * 社群简介
     */
    private String circleDesc;

    /**
     * 状态（0-禁用，1-正常）
     */
    private Integer status;

    /**
     * 作品数量
     */
    private Integer workCount;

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