package com.karson.common.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
@Data
public class UserFavoriteFolderRequest implements Serializable {
    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
    /**
     * 收藏夹ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;
    /**
     * 收藏夹名称
     */
    private String name;
    /**
     * 收藏夹描述
     */
    private String description;
    /**
     *  收藏夹封面
     */
    private String coverUrl;
}
