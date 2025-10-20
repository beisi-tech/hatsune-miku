package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户收藏记录表
 * @TableName ar_user_favorite_record
 */
@TableName(value ="ar_user_favorite_record")
@Data
public class UserFavoriteRecord implements Serializable {
    /**
     * 收藏记录ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID
     */
    private Integer uid;

    /**
     * 收藏夹ID
     */
    private Integer folderId;

    /**
     * 被收藏的实体ID
     */
    private Integer messageId;

    /**
     * 排序
     */
    private Integer sort;
    /**
     * 状态：1=收藏，0=取消收藏
     */
    private Boolean status;

    /**
     * 收藏时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}