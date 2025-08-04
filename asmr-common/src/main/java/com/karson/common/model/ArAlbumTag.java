package com.karson.common.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value ="ar_album_tags")
public class ArAlbumTag {
    private Integer albumId;
    private Integer tagId;
    private String status; // 0601/0602/0603


}