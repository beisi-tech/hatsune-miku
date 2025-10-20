package com.karson.service.service;

import com.karson.common.model.UserFavoriteRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_favorite_record(用户收藏记录表)】的数据库操作Service
* @createDate 2025-09-04 14:08:51
*/
public interface UserFavoriteRecordService extends IService<UserFavoriteRecord> {

    void updateByIdBatch(List<Integer> unFavoriteIds, Integer folderId);
}
