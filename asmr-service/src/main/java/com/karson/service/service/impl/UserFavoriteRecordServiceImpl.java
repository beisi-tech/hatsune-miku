package com.karson.service.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.model.UserFavoriteRecord;
import com.karson.common.util.RedisUtil;
import com.karson.service.service.UserFavoriteRecordService;
import com.karson.service.dao.UserFavoriteRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_favorite_record(用户收藏记录表)】的数据库操作Service实现
* @createDate 2025-09-04 14:08:51
*/
@Service
public class UserFavoriteRecordServiceImpl extends ServiceImpl<UserFavoriteRecordMapper, UserFavoriteRecord>
    implements UserFavoriteRecordService{
    @Autowired
    private UserFavoriteRecordMapper userFavoriteRecordMapper;
    @Autowired
    private RedisUtil redisUtil;
    private static final Long size = 20L;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateByIdBatch(List<Integer> unFavoriteIds, Integer folderId) {

        userFavoriteRecordMapper.removeById(unFavoriteIds);
        int uid = StpUtil.getLoginIdAsInt();
        String key = RedisConfig.ZSET_FAV_KEY + uid + ":" + folderId;
        redisUtil.deleteZSet(key);
    }
}




