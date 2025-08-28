package com.karson.service.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.constants.Constants;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.*;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.response.AlbumResponse;
import com.karson.common.util.AsmrUtil;
import com.karson.service.service.*;
import com.karson.service.dao.AlbumInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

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
    private TagStatService tagStatService;
    @Autowired
    private CirclesInfoService circlesInfoService;

    @Override
    public IPage<AlbumResponse> pageList(IPage<AlbumResponse> albumResponseIPage, AlbumSearchRequest albumSearchRequest) {
        return  albumInfoMapper.getPageList(albumResponseIPage,albumSearchRequest);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAlbumInfo(AlbumRequest albumRequest) {
        AlbumInfo albumInfo = BeanUtil.copyProperties(albumRequest, AlbumInfo.class);
        List<Integer> authorId = albumRequest.getAuthorId();
        CirclesInfo circlesInfo = circlesInfoService.getById(albumRequest.getCircleId());
        if (circlesInfo == null) {
            throw new AsmrException("ID参数非法");
        }
        circlesInfo.setWorkCount(circlesInfo.getWorkCount()+1);
        circlesInfoService.updateById(circlesInfo);
        super.save(albumInfo);
        // 保存作品和作者的关联信息
        List<AlbumAuthor> albumAuthors = new ArrayList<>();
        for (Integer id : authorId) {
            Author author = authorService.getById(id);
            LambdaUpdateWrapper<Author> authorUpdateWrapper = new LambdaUpdateWrapper<>();
            authorUpdateWrapper.set(Author::getWorkCount, author.getWorkCount()+1);
            authorUpdateWrapper.eq(Author::getId, id);
            authorService.update(authorUpdateWrapper);
            AlbumAuthor albumAuthor = new AlbumAuthor();
            albumAuthor.setAuthorId(id);
            albumAuthor.setAlbumId(albumInfo.getId());
            albumAuthors.add(albumAuthor);
        }
        albumAuthorService.saveBatch(albumAuthors);
        //标签作品关联信息
        List<Integer> tags = albumRequest.getTags();
        String tagsList = AsmrUtil.arrayToStringNoBrackets(tags);
        String[] tagList = tagsList.trim().split(",");
        List<ArAlbumTag> saveList = new ArrayList<>();
        List<TagStat> tagStatList = new ArrayList<>();
        for (String tagId : tagList) {
            Integer tagIdInteger = Integer.parseInt(tagId.trim());
            TagInfo tagInfo = tagInfoService.getById(tagIdInteger);
            LambdaUpdateWrapper<TagInfo> tagUpdateWrapper = new LambdaUpdateWrapper<>();
            tagUpdateWrapper.set(TagInfo::getNum,tagInfo.getNum() + 1);
            tagUpdateWrapper.eq(TagInfo::getId,tagIdInteger);
            tagInfoService.update(tagUpdateWrapper);
            ArAlbumTag tag = new ArAlbumTag();
            tag.setAlbumId(albumInfo.getId());
            tag.setTagId(tagIdInteger);
            tag.setStatus(Constants.TAG_NORMAL); // 这里默认保存持久化状态
            saveList.add(tag);
            TagStat tagStat = new TagStat();
            tagStat.setTagId(tagIdInteger);
            tagStat.setAlbumId(albumInfo.getId());
            tagStatList.add(tagStat);
        }
        albumTagsService.saveBatch(saveList);
        // 初始化专辑基础信息（播放量，订阅量等）
        List<AlbumStat> albumStats = buildAlbumStats(albumInfo.getId());
        albumStatService.saveBatch(albumStats);
        List<TagStat> tagStats = tagStatService.saveTagStat(tagStatList);
        tagStatService.saveBatch(tagStats);
    }

    @Override
    public AlbumResponse getAlbumInfoById(Integer albumId) {
        return albumInfoMapper.getAlbumInfoById(albumId);
    }

    @Override
    public AlbumResponse getAllAlbumById(Integer albumId) {
        return albumInfoMapper.getAllAlbumInfoById(albumId);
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




