package com.karson.common.response;

import lombok.Data;

/**
 * 游标分页实体类（不包含数据部分）
 * @author ZKS
 */
@Data
public class CursorPage {


    private boolean isBegin;


    private boolean isEnd;


    private String nextOffset;


    private String sessionId;


    private long totalCount;
}
