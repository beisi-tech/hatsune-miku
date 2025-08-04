package com.karson.common.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Tag(name="UserStatusRequest", description="用户状态对象")
public class UserStatusRequest {
    @Schema(description="用户id")
    private Integer uid;
    @Schema(description = "用户状态")
    private Boolean status;
}
