package com.karson.common.vo;

import lombok.Data;

/**
 * @author ZKS
 */
@Data
public class ReplyControl {
    /** 是否置顶 */
    private boolean isTop;
    /** 子评论相关文本 */
    private String subReplyEntryText;
    /** 发布时间 */
    private String timeDesc;
}
