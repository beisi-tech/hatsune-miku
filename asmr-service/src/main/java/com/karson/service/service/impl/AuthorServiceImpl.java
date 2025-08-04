package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
}




