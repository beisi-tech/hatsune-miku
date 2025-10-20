package com.karson.common.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentTabsHeader {

    private Integer count;
    private String name;
    /**
     *  评论状态 0-删除， 1 = 待审核，2，已审核 3， 屏蔽（审核未通过）
     */
    private Integer status;

}
