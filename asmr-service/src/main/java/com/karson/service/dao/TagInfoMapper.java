package com.karson.service.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.SystemMenu;
import com.karson.common.model.TagInfo;
import com.karson.common.response.TagResponse;

import java.util.List;

public interface TagInfoMapper extends BaseMapper<TagInfo> {
    IPage<TagResponse> pageList(IPage<TagResponse> tagInfoIPage);

    List<TagResponse> getTagByAlbumId(Integer id);
}
