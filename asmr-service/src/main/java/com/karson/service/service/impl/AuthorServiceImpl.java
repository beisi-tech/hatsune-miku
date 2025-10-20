package com.karson.service.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.constants.Constants;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.AlbumAuthor;
import com.karson.common.model.Author;
import com.karson.common.response.AuthorResponse;
import com.karson.service.service.AuthorService;
import com.karson.service.dao.AuthorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_author(作者表)】的数据库操作Service实现
* @createDate 2025-07-27 14:41:53
*/
@Service
public class AuthorServiceImpl extends ServiceImpl<AuthorMapper, Author>
    implements AuthorService{

    @Autowired
    private AuthorMapper authorMapper;
    @Override
    public IPage<AuthorResponse> pageList(IPage<AuthorResponse> authorInfoPage) {
        return authorMapper.getPageList(authorInfoPage);
    }
    @Override
    public Boolean operationWorkCount(Integer id, Integer num, String type) {
        UpdateWrapper<Author> updateWrapper = new UpdateWrapper<>();
        if (Constants.WORK_COUNT_ADD.equals(type)){
            updateWrapper.setSql(StrUtil.format("work_count = work_count + {}", num));
        }
        if (Constants.WORK_COUNT_DELETE.equals(type)){
            updateWrapper.setSql(StrUtil.format("work_count = work_count - {}", num));
            updateWrapper.last(StrUtil.format(" and (work_count - {} >= 0)", num));
        }
        updateWrapper.eq("id",id);
        boolean update = update(updateWrapper);
        if (!update) {
            throw new AsmrException("更新标签数量失败，标签Id = "+ id);
        }
        return true;
    }
}




