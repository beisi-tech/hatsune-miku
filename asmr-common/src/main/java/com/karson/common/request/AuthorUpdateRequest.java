package com.karson.common.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
@Data
public class AuthorUpdateRequest {
    /**
     * 作者ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 作者名称
     */
    @NotNull
    private String name;

    /**
     * 作者简介（bio=biography）
     */
    private String bio;
    /**
     * 作者头像
     */
    private String avatar;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;
}
