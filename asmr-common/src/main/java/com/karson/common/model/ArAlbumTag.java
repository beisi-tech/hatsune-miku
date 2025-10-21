package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

/**
 * @author ZKS
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value ="ar_album_tags")
public class ArAlbumTag {

    private Integer id;

    private Integer albumId;

    private Integer tagId;

    private Boolean isDefault;

    private Integer voteScore;

    private Integer agreeCount;

    private Integer disagreeCount;

    private String status;

    private Date createTime;

    private Date updateTime;

}