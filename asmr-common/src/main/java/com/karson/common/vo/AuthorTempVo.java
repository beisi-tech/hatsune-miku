package com.karson.common.vo;

import lombok.Data;

@Data
public class AuthorTempVo {
    /**
     * 作者ID（主键）
     */
    private Integer id;

    /**
     * 作者名称
     */
    private String name;
}
