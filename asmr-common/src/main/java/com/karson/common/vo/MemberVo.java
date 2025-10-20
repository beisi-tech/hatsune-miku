package com.karson.common.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
/**
 * @author ZKS
 */
@Data
public class MemberVo {
    @Schema(description="用户id")
    private Integer uid;
    @Schema(description="用户昵称")
    private String nickname;
    @Schema(description="用户头像")
    private String avatar;
}
