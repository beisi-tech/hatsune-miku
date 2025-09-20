package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.ActionCounts;
import com.karson.service.service.ActionCountsService;
import com.karson.service.dao.ActionCountsMapper;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_action_counts(实体聚合计数表（点赞/点踩/收藏）)】的数据库操作Service实现
* @createDate 2025-09-04 14:23:27
*/
@Service
public class ActionCountsServiceImpl extends ServiceImpl<ActionCountsMapper, ActionCounts>
    implements ActionCountsService{

}




