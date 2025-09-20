package com.karson.common.response;

import com.karson.common.model.AlbumComment;
import com.karson.common.model.AlbumInfo;
import com.karson.common.vo.MemberVo;
import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class CommentAlbumResponse {
    private Integer id;

    private Integer rootId;

    private Integer parentId;

    private String content;

    private Boolean isTop;

    private Integer replyCount;

    private MemberVo member;

    private AlbumInfo albumInfo;
}
