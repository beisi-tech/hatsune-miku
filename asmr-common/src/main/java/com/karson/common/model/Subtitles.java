package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 字幕文件表
 * @TableName ar_subtitles
 */
@TableName(value ="ar_subtitles")
@Data
public class Subtitles implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联专辑ID
     */
    private Integer albumId;

    /**
     * 关联的歌曲ID
     */
    private Integer trackId;

    /**
     * 字幕文件名（如xxx.lrc）
     */
    private String fileName;

    /**
     * 字幕文件存储路径（如果文件存在服务器）
     */
    private String filePath;

    /**
     * 字幕文件格式（lrc、srt等）
     */
    private String fileFormat;

    /**
     * 文件大小（字节）
     */
    private Long fileSize;

    /**
     * 上传时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;

    /**
     * 版本号（方便后续替换）
     */
    private Integer version;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}