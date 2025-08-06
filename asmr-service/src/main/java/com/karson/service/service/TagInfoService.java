package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.model.SystemAdmin;
import com.karson.common.model.TagInfo;
import com.karson.common.request.TagRequest;
import com.karson.common.response.TagResponse;

public interface TagInfoService  extends IService<TagInfo> {
    IPage<TagResponse> pageList(IPage<TagResponse> tagInfoIPage);

    boolean update(Integer id, TagRequest request);

}
