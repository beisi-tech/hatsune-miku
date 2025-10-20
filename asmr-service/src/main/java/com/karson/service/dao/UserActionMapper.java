package com.karson.service.dao;

import com.karson.common.model.ActionCounts;
import com.karson.common.model.UserAction;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_action(用户行为记录表（点赞/点踩/收藏）)】的数据库操作Mapper
* @createDate 2025-09-04 14:08:51
* @Entity com.karson.common.model.UserAction
*/
public interface UserActionMapper extends BaseMapper<UserAction> {

    List<Integer> getActiveUser();

    List<Integer> getActionAlbumIds();

    List<ActionCounts> getDayActions();
}




