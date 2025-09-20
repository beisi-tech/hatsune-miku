package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName ar_album_author
 */
@TableName(value ="ar_album_author")
@Data
public class AlbumAuthor implements Serializable {
    /**
     * 
     */
    private Integer albumId;

    /**
     * 
     */
    private Integer authorId;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}