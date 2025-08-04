package com.karson.common.constants;

public class RegularConstants {
    //只校验手机为11位
    public static final String PHONE_TWO = "^1\\d{10}$";

    //验证用户密码， 正确格式为：以字母开头，长度在6~18之间，只能包含字符、数字和下划线。
    public static final String PASSWORD = "^[a-zA-Z]\\w{5,17}$";

    //验证码， 正确格式为：6位数字验证码。
    public static final String VALIDATE_CODE_NUM_SIX = "^\\d{6}$";
}
