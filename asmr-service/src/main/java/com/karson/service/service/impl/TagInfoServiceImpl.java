package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.constants.Constants;
import com.karson.common.model.SystemRole;
import com.karson.common.model.TagInfo;
import com.karson.common.model.TagStat;
import com.karson.common.request.TagRequest;
import com.karson.common.response.TagResponse;
import com.karson.service.dao.SystemRoleMapper;
import com.karson.service.dao.TagInfoMapper;
import com.karson.service.service.TagInfoService;
import com.karson.service.service.TagStatService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class TagInfoServiceImpl extends ServiceImpl<TagInfoMapper, TagInfo> implements TagInfoService {
    @Autowired
    private TagInfoMapper tagInfoMapper;

    @Override
    public IPage<TagResponse> pageList(IPage<TagResponse> tagInfoIPage) {
        return tagInfoMapper.pageList(tagInfoIPage);
    }

    @Override
    public boolean update(Integer id, TagRequest request) {
        try {
            TagInfo tagInfo = new TagInfo();
            BeanUtils.copyProperties(request, tagInfo);
            tagInfo.setId(id);
            updateById(tagInfo);
            return true;
        } catch (Exception e) {
            return false;
        }
    }




}
