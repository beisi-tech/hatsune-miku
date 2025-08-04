package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 身份管理表
 * @TableName ar_system_role
 */
@TableName(value ="ar_system_role")
@Data
public class SystemRole {
    /**
     * 身份管理id
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 身份管理名称
     */
    private String roleName;
    /**
     * 身份管理名称
     */
    private String description;
    /**
     * 状态
     */
    private Boolean status;

    /**
     * 创建时间
     */
    private Date createdat;

    /**
     * 更新时间
     */
    private Date updatedat;

}