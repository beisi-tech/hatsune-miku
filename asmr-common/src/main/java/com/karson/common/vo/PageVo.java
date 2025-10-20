package com.karson.common.vo;

import lombok.Data;

import java.util.List;
@Data
public class PageVo<T> {
    private Long total;
    private Integer current;
    private Integer size;
    private Integer pages;
    private List<T> records;
}
