package com.karson.common.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class UserFavoriteFolderResponse implements Serializable {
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
     *  简介
     */
    private String description;
    /**
     *  收藏夹封面
     */
    private String coverUrl;

    /**
     * 是否默认收藏夹：1=是，0=否
     */
    private Boolean isDefault;

    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 该文件夹的内容数
     */
    @TableField
    private Integer folderNum;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}