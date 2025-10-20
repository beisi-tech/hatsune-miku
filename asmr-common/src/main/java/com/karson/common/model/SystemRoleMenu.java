package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 角色菜单关联表
 * @TableName ar_system_role_menu
 */
@TableName(value ="ar_system_role_menu")
@Data
public class SystemRoleMenu implements Serializable {
    /**
     * 角色id
     */
    @TableId
    private Integer rid;

    /**
     * 权限id
     */
    private Integer menuId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}