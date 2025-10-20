package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.Map;

import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

/**
 * 评论表
 * @author ZKS
 * @TableName ar_album_comment
 */
@TableName(value ="ar_album_comment")
@Data
public class AlbumComment implements Serializable {
    /**
     * 评论id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 根评论
     */
    private Integer rootId;
    /**
     * 父评论id（为空表示根评论）
     */
    private Integer parentId;

    /**
     * 评论实体id
     */
    private Integer messageId;

    /**
     * 评论正文
     */
    private  String content;

    @TableField(value = "`like`")
    private Integer like;

    private Integer dislike;

    /**
     * 发布人id
     */
    private Integer userId;

    /**
     * 评论状态（0正常,1审核中,2删除,3屏蔽等）
     */
    private Integer status;
    /**
     * 是否置顶
     */
    private Boolean isTop;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}