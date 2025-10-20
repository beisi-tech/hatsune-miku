package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value ="ar_album_tags")
public class ArAlbumTag {
    private Integer albumId;
    private Integer tagId;
    private String status; // 0601/0602/0603

    public ArAlbumTag(Integer albumId, Integer tagId) {
        this.albumId = albumId;
        this.tagId = tagId;
    }
}