package com.karson.common.response;

import lombok.Data;

import java.util.List;
/**
 * @author ZKS
 */
@Data
public class RepliesResponse {

    private CursorPage cursor;

    private List<CommentResponse> replies;

    private List<CommentResponse> topReplies;

}
