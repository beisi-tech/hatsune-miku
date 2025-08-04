package com.karson.common.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
@Data
public class SystemAdminResponse {
    @Schema(description="后台管理员表ID")
    private Integer id;

    @Schema(description="后台管理员账号")
    private String account;

    @Schema(description="后台管理员姓名")
    private String realName;

    @Schema(description="手机号码")
    private String phone;
}
