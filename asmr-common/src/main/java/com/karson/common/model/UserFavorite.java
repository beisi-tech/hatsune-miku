package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户收藏夹表
 * @TableName ar_user_favorite
 */
@TableName(value ="ar_user_favorite")
@Data
public class UserFavorite implements Serializable {
    /**
     * 收藏夹ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID，谁创建的收藏夹
     */
    private Integer uid;

    /**
     * 收藏夹名称
     */
    private String name;

    /**
     * 收藏夹容量
     */
    private Integer capacity;
    /**
     * 收藏夹描述
     */
    private String description;

    /**
     * 是否默认收藏夹：1=是，0=否
     */
    private Boolean isDefault;
    /**
     *  收藏夹封面
     */
    private String coverUrl;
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