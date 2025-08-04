package com.karson.common.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

@Data
public class AuthorResponse {
    /**
     * 作者ID（主键）
     */
    private Integer id;

    /**
     * 作者名称
     */
    private String name;

    /**
     * 作者简介（bio=biography）
     */
    private String bio;

    /**
     * 作品数量
     */
    private Integer workCount;
    /**
     * 作者头像
     */
    private String avatar;
}
