package com.karson.service.dao;

import com.karson.common.model.UserFavorite;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.karson.common.response.UserFavoriteFolderResponse;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_favorite(用户收藏夹表)】的数据库操作Mapper
* @createDate 2025-09-04 14:08:51
* @Entity com.karson.common.model.UserFavorite
*/
public interface UserFavoriteMapper extends BaseMapper<UserFavorite> {

    List<UserFavoriteFolderResponse> getFavFolder(Integer uid);
}




