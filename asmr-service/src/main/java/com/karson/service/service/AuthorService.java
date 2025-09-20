package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.Author;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.response.AuthorResponse;

/**
* @author ZKS
* @description 针对表【ar_author(作者表)】的数据库操作Service
* @createDate 2025-07-27 14:41:53
*/
public interface AuthorService extends IService<Author> {

    IPage<AuthorResponse> pageList(IPage<AuthorResponse> authorInfoPage);

    Boolean operationWorkCount(Integer id,Integer num,String type);
}
