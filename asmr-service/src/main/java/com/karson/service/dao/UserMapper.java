package com.karson.service.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.User;
import com.karson.common.request.UserSearchRequest;
import com.karson.common.response.UserResponse;

/**
* @author ZKS
* @description 针对表【ar_user(用户表)】的数据库操作Mapper
* @createDate 2025-07-01 21:51:24
* @Entity common.model.User
*/
public interface UserMapper extends BaseMapper<User> {
    IPage<UserResponse> pageList(IPage<UserResponse> userResponsePage, UserSearchRequest request);
}




