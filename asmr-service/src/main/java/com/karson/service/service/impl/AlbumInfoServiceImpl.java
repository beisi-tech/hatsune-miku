package com.karson.service.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.hash.Hash;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.constants.BusinessConstants;
import com.karson.common.constants.Constants;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.*;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.response.AlbumRJCode;
import com.karson.common.response.AlbumResponse;
import com.karson.common.util.AsmrUtil;
import com.karson.service.dao.AlbumAuthorMapper;
import com.karson.service.dao.AlbumTagsMapper;
import com.karson.service.service.*;
import com.karson.service.dao.AlbumInfoMapper;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author ZKS
* @description 针对表【ar_album_info(专辑信息)】的数据库操作Service实现
* @createDate 2025-07-10 13:41:05
*/
@Service
public class AlbumInfoServiceImpl extends ServiceImpl<AlbumInfoMapper, AlbumInfo>
    implements AlbumInfoService{
    @Autowired
    private AlbumInfoMapper albumInfoMapper;
    @Autowired
    private AlbumStatService albumStatService;
    @Autowired
    private AlbumTagsService albumTagsService;
    @Autowired
    private TagInfoService tagInfoService;
    @Autowired
    private AuthorService authorService;
    @Autowired
    private AlbumAuthorService albumAuthorService;
    @Autowired
    private CirclesInfoService circlesInfoService;
    @Autowired
    private ActionCountsService actionCountsService;
    @Override
    public IPage<AlbumResponse> pageList(IPage<AlbumResponse> albumResponseIPage, AlbumSearchRequest albumSearchRequest) {
        return  albumInfoMapper.getPageList(albumResponseIPage,albumSearchRequest);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAlbumInfo(AlbumRequest albumRequest) {
        AlbumInfo albumInfo = saveOrUpdateGenAlbumInfo(albumRequest);
        albumRequest.setId(albumInfo.getId());
        // 初始化专辑基础信息（播放量，订阅量等）
        List<AlbumStat> albumStats = buildAlbumStats(albumInfo.getId());
        albumStatService.saveBatch(albumStats);
        ActionCounts albumCount = new ActionCounts();
        albumCount.setType(BusinessConstants.BUSINESS_ALBUM);
        albumCount.setMessageId(albumRequest.getId());
        // 设置业务ID
        albumCount.setBusinessId(albumRequest.getId());
        albumCount.setFavoriteCount(0);
        albumCount.setDislikeCount(0);
        albumCount.setLikeCount(0);
        actionCountsService.save(albumCount);
    }

    /**
     * 保存元信息
     * @param albumRequest
     * @return
     */
    private AlbumInfo saveOrUpdateGenAlbumInfo(AlbumRequest albumRequest){
        List<Integer> tags = albumRequest.getTags();
        if (tags.size() > 20){
            throw new AsmrException("标签数量过多");
        }
        List<Integer> authorId = albumRequest.getAuthorId();
        if (authorId.size() > 10){
            throw new AsmrException("作者人数过多，如有需要请联系管理员");
        }
        AlbumInfo albumInfo = BeanUtil.copyProperties(albumRequest, AlbumInfo.class);
        Integer circleId = albumRequest.getCircleId();
        if (circleId == null) {
            throw new AsmrException("circleId is null");
        }
        // 社团作品数 + 1
        circlesInfoService.operationWorkCount(circleId,1,Constants.WORK_COUNT_ADD);
        super.saveOrUpdate(albumInfo);
        // 保存作品和作者的关联信息
        List<AlbumAuthor> albumAuthors = new ArrayList<>();
        for (Integer id : authorId) {
            // 作者作品数加1
            authorService.operationWorkCount(id,1,Constants.WORK_COUNT_ADD);
            AlbumAuthor albumAuthor = new AlbumAuthor();
            albumAuthor.setAuthorId(id);
            albumAuthor.setAlbumId(albumInfo.getId());
            albumAuthors.add(albumAuthor);
        }
        albumAuthorService.saveBatch(albumAuthors);
        //标签作品关联信息

        List<ArAlbumTag> saveList = new ArrayList<>();

        for (Integer tagId : tags) {
            //标签数量新增
            tagInfoService.operationWorkCount(tagId,1,Constants.WORK_COUNT_ADD);
            // 保存关联关系
            ArAlbumTag tag = new ArAlbumTag();
            tag.setAlbumId(albumInfo.getId());
            tag.setTagId(tagId);
            // 这里默认保存持久化状态
            tag.setStatus(Constants.TAG_NORMAL);
            saveList.add(tag);
        }
        albumTagsService.saveBatch(saveList);

        return albumInfo;
    }

    @Override
    public AlbumResponse getAlbumInfoById(Integer albumId) {
        return albumInfoMapper.getAllAlbumInfoById(albumId);
    }

    @Override
    public AlbumResponse getAllAlbumById(Integer albumId) {
        return albumInfoMapper.getAllAlbumInfoById(albumId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeByAlbumId(Integer albumId) {
        // 删除元信息
        albumInfoMapper.deleteById(albumId);
        // 删除统计数量
        LambdaQueryWrapper<AlbumStat> albumStatLambdaQueryWrapper = new LambdaQueryWrapper<>();
        albumStatLambdaQueryWrapper.eq(AlbumStat::getAlbumId,albumId);
        albumStatService.remove(albumStatLambdaQueryWrapper);
        // 删除关联点赞记录数
        LambdaQueryWrapper<ActionCounts> actionCountsQueryWrapper = new LambdaQueryWrapper<>();
        actionCountsQueryWrapper.eq(ActionCounts::getMessageId,albumId);
        actionCountsService.remove(actionCountsQueryWrapper);
        // 获取该专辑标签列表
        List<Integer> tagIds = albumTagsService.getTagListWithAlbumId(albumId);
        // 该标签下作品数减1
        tagIds.forEach(tagId->{
            tagInfoService.operationWorkCount(tagId,1,Constants.WORK_COUNT_DELETE);
        });
        // 作者作品数量 - 1
        List<Integer> authorIds = albumAuthorService.getAuthorListWithAlbumId(albumId);
        authorIds.forEach(authorId->{
            authorService.operationWorkCount(authorId,1,Constants.WORK_COUNT_DELETE);
        });
        // 社团作品数量 -1
        LambdaQueryWrapper<AlbumInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AlbumInfo::getId,albumId);
        AlbumInfo albumInfo = getOne(queryWrapper);
        circlesInfoService.operationWorkCount(albumInfo.getCircleId(),1,Constants.WORK_COUNT_DELETE);
        // 删除关联关系
        LambdaQueryWrapper<ArAlbumTag> albumTagWrapper = new LambdaQueryWrapper<>();
        albumTagWrapper.eq(ArAlbumTag::getAlbumId,albumId);
        albumTagsService.remove(albumTagWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveTag(Integer albumId, Integer tagId) {
        LambdaQueryWrapper<ArAlbumTag> albumTagQueryWrapper = new LambdaQueryWrapper<>();
        albumTagQueryWrapper.eq(ArAlbumTag::getAlbumId,albumId);
        albumTagQueryWrapper.eq(ArAlbumTag::getTagId,tagId);
        long count = albumTagsService.count(albumTagQueryWrapper);
        if (count > 0) {
            // 该专辑已有标签 ， 默认用户点赞
            LambdaUpdateWrapper<ActionCounts> actionUpdateWrapper = new LambdaUpdateWrapper<>();
            actionUpdateWrapper.eq(ActionCounts::getMessageId,albumId);
            actionUpdateWrapper.eq(ActionCounts::getBusinessId,tagId);
            actionUpdateWrapper.setSql("like_count = like_count + 1");
            return actionCountsService.update(actionUpdateWrapper);
        }
        // 添加用户自定义标签，关联表
        ArAlbumTag arAlbumTag = new ArAlbumTag();
        arAlbumTag.setAlbumId(albumId);
        arAlbumTag.setTagId(tagId);
        arAlbumTag.setStatus(Constants.TAG_LOW_ORIGINALITY);
        boolean flag = albumTagsService.save(arAlbumTag);
        if (!flag) {
            return false;
        }
        //数量 + 1
        tagInfoService.operationWorkCount(tagId,1,Constants.WORK_COUNT_ADD);
        // 初始化用户对标签的行为
        ActionCounts actionCounts = new ActionCounts();
        actionCounts.setMessageId(albumId);
        // 设置业务ID
        actionCounts.setBusinessId(tagId);
        actionCounts.setDislikeCount(0);
        actionCounts.setLikeCount(0);
        actionCounts.setFavoriteCount(0);
        return actionCountsService.save(actionCounts);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editAlbumInfo(AlbumRequest albumRequest) {
        // 先删除所有关联关系
        LambdaQueryWrapper<ArAlbumTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArAlbumTag::getAlbumId,albumRequest.getId());
        //之前有的标签
        List<ArAlbumTag> list = albumTagsService.list(queryWrapper);

        // 现在的标签
        List<Integer> tags = albumRequest.getTags();
        Set<Integer> existTagIds;
        if (!list.isEmpty()) {
            // 先把已经存在的 tagId 收集成 Set，查找更高效
            existTagIds = list.stream()
                    .map(ArAlbumTag::getTagId)
                    .collect(Collectors.toSet());
        } else {
            existTagIds = new HashSet<>();
        }
        if (!existTagIds.isEmpty()){
            // 之前的标签不为空，减少对应作品数
            existTagIds.forEach(tagId->{
                tagInfoService.operationWorkCount(tagId,1,Constants.WORK_COUNT_DELETE);
            });
            // 删除关联关系
            albumTagsService.remove(queryWrapper);
        }
        // 找出还没初始化标签统计表的 tagId 标签统计表不做删除
        List<Integer> noInitTagId = tags.stream()
                .filter(tagId -> !existTagIds.contains(tagId))
                .toList();
        LambdaQueryWrapper<AlbumAuthor> albumAuthorWrapper = new LambdaQueryWrapper<>();
        albumAuthorWrapper.eq(AlbumAuthor::getAlbumId,albumRequest.getId());
        albumAuthorService.remove(albumAuthorWrapper);
        //保存重新保存元信息
        saveOrUpdateGenAlbumInfo(albumRequest);
    }

    @Override
    public List<AlbumRJCode> getAlbumRJCode() {
        return albumInfoMapper.getAlbumRJCode();
    }


    public List<AlbumStat> buildAlbumStats(Integer id){
        List<AlbumStat> albumStats = new ArrayList<>(4);
        initStat(id,albumStats,Constants.PLAY_NUM_ALBUM);
        initStat(id,albumStats,Constants.SUBSCRIBE_NUM_ALBUM);
        initStat(id,albumStats, Constants.BUY_NUM_ALBUM);
        initStat(id,albumStats,Constants.COMMENT_NUM_ALBUM);
        return albumStats;
    }
    public void initStat(Integer id,List<AlbumStat> albumStats,String statType){
        AlbumStat albumStat = new AlbumStat();
        albumStat.setAlbumId(id);
        albumStat.setStatType(statType);
        albumStat.setStatNum(0);
        albumStats.add(albumStat);
    }

}




