package com.karson.common.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.karson.common.model.User;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
/**
 * @author ZKS
 */
@Data
public class UserVo {
    @Schema(description="用户id")
    @TableId(value = "uid", type = IdType.AUTO)
    private Integer uid;
    @Schema(description="用户账号")
    private String account;
    @Schema(description="真实姓名")
    private String realName;
    @Schema(description="生日")
    private String birthday;
    @Schema(description="身份证号码")
    private String cardId;
    @Schema(description="用户备注")
    private String mark;
    @Schema(description="用户昵称")
    private String nickname;
    @Schema(description="用户头像")
    private String avatar;
    @Schema(description="手机号码")
    private String phone;
    @Schema(description="添加ip")
    private String addIp;
    @Schema(description="最后一次登录ip")
    private String lastIp;
    @Schema(description="最后一次登录时间")
    private Date lastLoginTime;
}
