package com.karson.common.vo;

import lombok.Data;

@Data
public class ActionStatusVo {
    /** 是否点赞 */
    private boolean liked;

    /** 是否点踩 */
    private boolean disliked;

    /** 是否收藏 */
    private boolean favorited;

    /** 当前点赞数 */
    private int likeCount;

    /** 当前点踩数 */
    private int dislikeCount;

    /** 当前收藏数 */
    private int favoriteCount;

}
