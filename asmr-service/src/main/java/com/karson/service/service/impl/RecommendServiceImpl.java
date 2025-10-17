package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.constants.Constants;
import com.karson.common.enums.EntityType;
import com.karson.common.exception.AsmrException;
import com.karson.common.model.*;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.request.PageParamRequest;
import com.karson.common.response.AlbumResponse;
import com.karson.common.response.AuthorResponse;
import com.karson.common.util.RedisUtil;
import com.karson.common.vo.CircleVo;
import com.karson.common.vo.PageVo;
import com.karson.common.vo.TagVo;
import com.karson.service.dao.AlbumInfoMapper;
import com.karson.service.dao.BehaviorWeightMapper;
import com.karson.service.dao.UserActionMapper;
import com.karson.service.service.AlbumInfoService;
import com.karson.service.service.EntityTypeDictService;
import com.karson.service.service.HotRecommendService;
import com.karson.service.service.RecommendService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

/**
 * @author ZKS
 */
@Slf4j
@Service
public class RecommendServiceImpl implements RecommendService {
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private AlbumInfoMapper albumInfoMapper;
    @Autowired
    private AlbumInfoService albumInfoService;
    @Autowired
    private EntityTypeDictService entityTypeDictService;
    @Autowired
    @Qualifier("taskExecutor")
    private ThreadPoolTaskExecutor taskExecutor;
    @Autowired
    private UserActionMapper userActionMapper;
    @Autowired
    private BehaviorWeightMapper behaviorWeightMapper;
    @Autowired
    private HotRecommendService hotRecommendService;

    @Override
    public List<AlbumResponse> getCandidateAlbums(Integer uid) {
        String tagWeightKey = RedisConfig.USER_WEIGHT_KEY + uid + ":" + EntityType.TAG.getCode();
        String authorWeightKey = RedisConfig.USER_WEIGHT_KEY + uid + ":" + EntityType.AUTHOR.getCode();
        String circleWeightKey = RedisConfig.USER_WEIGHT_KEY + uid + ":" + EntityType.CIRCLE.getCode();

        // 1. 取出用户兴趣ID
        List<Integer> tagIds = getTopIds(tagWeightKey, 10);
        List<Integer> authorIds = getTopIds(authorWeightKey, 2);
        List<Integer> circleIds = getTopIds(circleWeightKey, 1);

        if (tagIds.isEmpty() && authorIds.isEmpty() && circleIds.isEmpty()) {
            return Collections.emptyList();
        }

        // 2. 构建权重映射
        Map<Integer, Double> tagsWeight = getScoreMap(tagWeightKey, tagIds);
        Map<Integer, Double> authorsWeight = getScoreMap(authorWeightKey, authorIds);
        Map<Integer, Double> circlesWeight = getScoreMap(circleWeightKey, circleIds);

        // 3. 构建查询请求
        AlbumSearchRequest albumSearchByTag= new AlbumSearchRequest();
        AlbumSearchRequest albumSearchByAuthor = new AlbumSearchRequest();
        AlbumSearchRequest albumSearchByCircle= new AlbumSearchRequest();

        albumSearchByAuthor.setIncludeAuthorIds(authorIds);
        albumSearchByCircle.setIncludeCircleIds(circleIds);
        albumSearchByTag.setIncludeTagIds(tagIds);
        // 各个标签权重总和
        double tagSum = tagsWeight.values().stream().mapToDouble(Double::doubleValue).sum();
        double authorSum = authorsWeight.values().stream().mapToDouble(Double::doubleValue).sum();
        double circleSum = circlesWeight.values().stream().mapToDouble(Double::doubleValue).sum();


        // 计算召回数量
        List<Integer> tagCandidateIds = getSimilarityByWeight(albumSearchByTag,tagSum,EntityType.TAG);
        List<Integer> authorCandidateIds = getSimilarityByWeight(albumSearchByAuthor,authorSum,EntityType.AUTHOR);
        List<Integer> circleCandidateIds = getSimilarityByWeight(albumSearchByCircle,circleSum,EntityType.CIRCLE);

        Set<Integer> candidateSet = new HashSet<>();
        candidateSet.addAll(tagCandidateIds);
        candidateSet.addAll(authorCandidateIds);
        candidateSet.addAll(circleCandidateIds);
        List<Integer> candidateIds = new ArrayList<>(candidateSet);
        if (candidateIds.isEmpty()) {
            return Collections.emptyList();
        }

        // 4. 分批 + 并行查询每批500条
        int batchSize = 500;
        int totalBatch = (candidateIds.size() + batchSize - 1) / batchSize;

        List<Future<List<AbstractMap.SimpleEntry<AlbumResponse, Double>>>> futures = new ArrayList<>();
        for (int i = 0; i < totalBatch; i++) {
            int start = i * batchSize;
            int end = Math.min((i + 1) * batchSize, candidateIds.size());
            List<Integer> batchIds = candidateIds.subList(start, end);

            futures.add(taskExecutor.submit(() -> {
                List<AlbumResponse> batchAlbums = albumInfoMapper.getAlbumByIds(batchIds);
                return batchAlbums.stream()
                        .map(album -> new AbstractMap.SimpleEntry<>(
                                album,
                                calcScore(album, tagsWeight, authorsWeight, circlesWeight)
                        ))
                        .collect(Collectors.toList());
            }));
        }

        // 5. 收集并合并所有批次结果
        List<AbstractMap.SimpleEntry<AlbumResponse, Double>> allEntries = new ArrayList<>();
        for (Future<List<AbstractMap.SimpleEntry<AlbumResponse, Double>>> future : futures) {
            try {
                allEntries.addAll(future.get());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 6. 按分数降序排序，取前200
        List<AlbumResponse> res = allEntries.stream()
                .sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
                .limit(200)
                .map(Map.Entry::getKey)
                .toList();
        return new ArrayList<>(res);
    }

    private List<Integer> getSimilarityByWeight(AlbumSearchRequest albumSearchRequest, double weight, EntityType entityType) {
        EntityTypeDict entityDict = entityTypeDictService.getById(entityType.getCode());
        // 权重总和 * 权重系数 = 得到召回数量
        Integer weightCount = (int) Math.floor(weight + entityDict.getRecalledCount());
        /**
         * 召回逻辑目前只随机进行取值 （current）
         *  等待下个版本迭代， 从当前热门候选集中，以及最近更新中取出召回结果
         */
        // TODO
        List<Integer> candidateIds = albumInfoMapper.getCandidateIds(albumSearchRequest,weightCount);
        return candidateIds;
    }

    private Double calcScore(AlbumResponse album, Map<Integer, Double> tagsWeight, Map<Integer, Double> authorsWeight, Map<Integer, Double> circlesWeight) {
        double score = 0.0;

        List<TagVo> tags = album.getTags();
        if (tags != null) {
            for (TagVo tag : tags) {
                score += tagsWeight.getOrDefault(tag.getId(), 0.0);
            }
        }

        List<AuthorResponse> authors = album.getAuthorId();
        if (authors != null) {
            for (AuthorResponse author : authors) {
                score += authorsWeight.getOrDefault(author.getId(), 0.0);
            }
        }

        CircleVo circleVo = album.getCircleVo();
        if (circleVo != null) {
            score += circlesWeight.getOrDefault(circleVo.getCircleId(), 0.0);
        }
        return score;
    }

    private List<Integer> getTopIds(String key, int topN) {
        Set<Object> entityIds = redisUtil.getLatest(key, topN);
        if (entityIds == null || entityIds.isEmpty()) {
            return Collections.emptyList();
        }

        return entityIds.stream()
                .map(Object::toString)
                .map(Integer::valueOf)
                .collect(Collectors.toList());
    }
    private Map<Integer, Double> getScoreMap(String key, List<Integer> ids) {
        Map<Integer, Double> map = new HashMap<>(ids.size());
        ids.forEach(id -> {
            Double score = redisUtil.zScore(key, id);
            map.put(id, score);
        });
        return map;
    }
    @Override
    public List<AlbumResponse> getRecommendAlbums(Integer uid) {
        return getCandidateAlbums(uid);
    }

    @Override
    public void getRecommendList(List<Integer> uid) {
        uid.forEach(id -> {
            String key = RedisConfig.USER_RECOMMEND_KEY + id;
            List<AlbumResponse> recommendAlbums = getRecommendAlbums(id);
            redisUtil.set(key, recommendAlbums);
        });
    }

    /**
     * 当日热播
     * @return
     */
    @Override
    public Map<Object, Double> getDayHotRecommendTask() {
        // 聚合当天的操作记录
        List<ActionCounts> actionCounts = userActionMapper.getDayActions();
        if (actionCounts.isEmpty()) {
            return Collections.emptyMap();
        }

        List<Integer> albumIds = actionCounts.stream()
                .map(ActionCounts::getMessageId)
                .toList();

        Map<Integer, ActionCounts> actionCountsMap = actionCounts.stream()
                .collect(Collectors.toMap(ActionCounts::getMessageId, a -> a));

        // 一次性查出所有专辑信息（AlbumInfo）
        List<AlbumInfo> albumInfoList = albumInfoService.listByIds(albumIds);
        Map<Integer, AlbumInfo> albumMap = albumInfoList.stream()
                .collect(Collectors.toMap(AlbumInfo::getId, a -> a));

        // 行为权重表只查一次
        List<BehaviorWeight> weights = behaviorWeightMapper.selectList(
                new LambdaQueryWrapper<BehaviorWeight>().eq(BehaviorWeight::getIsDel, false)
        );
        Map<String, Double> weightMap = weights.stream()
                .collect(Collectors.toMap(BehaviorWeight::getBehavior, BehaviorWeight::getWeight));

        // 调用热度计算服务并计算所有分数
        Map<Object, Double> hotAlbums = new HashMap<>(albumIds.size());
        for (Integer albumId : albumIds) {
            ActionCounts actionCount = actionCountsMap.get(albumId);
            AlbumInfo albumInfo = albumMap.get(albumId);
            if (actionCount == null || albumInfo == null) {
                continue;
            }

            double hotScore = albumInfoService.computeHotScore(actionCount, weightMap);
            hotAlbums.put(albumId, hotScore);
        }

        // 只保留分数前 50 名
        return hotAlbums.entrySet()
                .stream()
                .sorted(Map.Entry.<Object, Double>comparingByValue(Comparator.reverseOrder()))
                .limit(50)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    /**
     * 定时任务触发
     * 保存当天结算的热播排行，用于数据兜底，以及数据分析
     */
    @Override
    public void dailySettlement() {
        Map<Object, Double> dailyContent = getDayHotRecommendTask();
        if (dailyContent == null) {
            // 当日没有用户产生行为
            return;
        }
        // 按 value（热度分数）倒序排序
        List<Map.Entry<Object, Double>> sortedList = dailyContent.entrySet()
                .stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .toList();
        List<HotRecommend> hotList = new ArrayList<>();
        int rank = 1;

        for (Map.Entry<Object, Double> entry : sortedList) {
            HotRecommend hot = new HotRecommend();
            hot.setMessageId((Integer) entry.getKey());
            hot.setHotScore(BigDecimal.valueOf(entry.getValue()));
            hot.setRankIndex(rank++);
            hot.setRankDate(new Date());
            hotList.add(hot);
        }
        hotRecommendService.saveBatch(hotList);
    }

    @Override
    public PageVo<AlbumResponse> getHotRecommendList(String period, PageParamRequest pageParamRequest) {
        String key = RedisConfig.HOT_ALBUMS + period;
        int startIndex = (pageParamRequest.getCurrent() - 1) * pageParamRequest.getSize();
        PageVo<AlbumResponse> pageVo = new PageVo<>();
        pageVo.setCurrent(pageParamRequest.getCurrent());
        pageVo.setSize(pageParamRequest.getSize());
        if (redisUtil.exists(key)){
            long size = redisUtil.size(key);
            if (startIndex >= size){
                throw new AsmrException("分页参数异常");
            }
            Set<Object> page = redisUtil.getPage(key, pageParamRequest.getCurrent(), pageParamRequest.getSize());
            List<Integer> ids = page.stream()
                    .map(Object::toString)
                    .map(Integer::valueOf)
                    .toList();
            if (size <= 20){
                //拉取昨日的推荐暂时补充数据
                List<Integer> lastRecommend =  hotRecommendService.getLastRecommend();
                LinkedHashSet<Integer> mergedSet = new LinkedHashSet<>(ids);
                // 自动去重且保留插入顺序
                mergedSet.addAll(lastRecommend);
                ids = new ArrayList<>(mergedSet);
            }
            pageVo.setTotal(size);
            pageVo.setPages((int) ((size + pageParamRequest.getSize() - 1) / pageParamRequest.getSize()));
            List<AlbumResponse> albumInfoByIds = albumInfoService.getAlbumInfoByIds(ids);
            pageVo.setRecords(albumInfoByIds);
            return pageVo;
        }
        // 缓存未命中
        if (Objects.equals(period, Constants.TERM_DAY)){
            // 当日热播查询
            Map<Object, Double> dayHotRecommend = getDayHotRecommendTask();
            if (dayHotRecommend == null) {
                // 当日没有用户产生行为,获取昨日数据
              List<Integer> ids =  hotRecommendService.getLastRecommend();
                pageVo.setTotal((long) ids.size());
                pageVo.setPages((ids.size() + pageParamRequest.getSize() - 1) / pageParamRequest.getSize());
                List<AlbumResponse> albumInfoByIds = albumInfoService.getAlbumInfoByIds(ids);
                pageVo.setRecords(albumInfoByIds);
              return pageVo;
            }
            //每小时重新计算一下当前热播
            redisUtil.zAddBatch(key,dayHotRecommend);
            redisUtil.expire(key,RedisConfig.CACHE_TTL_SECONDS);
            List<Integer> ids = dayHotRecommend.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .map(e -> Integer.parseInt(e.getKey().toString()))
                    .toList();
            pageVo.setTotal((long) ids.size());
            pageVo.setPages((ids.size() + pageParamRequest.getSize() - 1) / pageParamRequest.getSize());
            List<AlbumResponse> albumInfoByIds = albumInfoService.getAlbumInfoByIds(ids);
            pageVo.setRecords(albumInfoByIds);
            return pageVo;
        }
        return new PageVo<>();
    }

    @Override
    public void monthSettlement() {
        // 1. 查询上个月更新的专辑
        List<AlbumInfo> albumInfos = albumInfoMapper.monthSettlement();
        if (albumInfos == null || albumInfos.isEmpty()) {
            log.info("上个月没有更新的专辑");
            return;
        }
        // 2.1 如果上个月有更新则删除现有缓存重新拉取
        String key = RedisConfig.HOT_ALBUMS + Constants.TERM_MONTH;
        redisUtil.delete(key);
        // 2.2 计算热度值（或者已有的 hotScore）
        Map<Object, Double> hotAlbums = new HashMap<>(albumInfos.size());
        for (AlbumInfo album : albumInfos) {
            double score = album.getHotScore() != null ? album.getHotScore().doubleValue() : 0.0;
            hotAlbums.put(album.getId(), score);
        }
        // 3. 存入 Redis ZSet（按热度排序）
        redisUtil.zAddBatch(key, hotAlbums);
    }

    @Override
    public PageVo<AlbumResponse> getAllHotRank(PageParamRequest pageParamRequest) {
        String key = RedisConfig.HOT_RANK;
        int startIndex = (pageParamRequest.getCurrent() - 1) * pageParamRequest.getSize();
        PageVo<AlbumResponse> pageVo = new PageVo<>();
        pageVo.setCurrent(pageParamRequest.getCurrent());
        pageVo.setSize(pageParamRequest.getSize());
        if (redisUtil.exists(key)) {
            long size = redisUtil.size(key);
            if (startIndex >= size) {
                throw new AsmrException("分页参数异常");
            }
            Set<Object> page = redisUtil.getPage(key, pageParamRequest.getCurrent(), pageParamRequest.getSize());
            List<Integer> ids = page.stream()
                    .map(Object::toString)
                    .map(Integer::valueOf)
                    .toList();
            pageVo.setTotal(size);
            pageVo.setPages((int) ((size + pageParamRequest.getSize() - 1) / pageParamRequest.getSize()));
            List<AlbumResponse> albumInfoByIds = albumInfoService.getAlbumInfoByIds(ids);
            pageVo.setRecords(albumInfoByIds);
        }
        return pageVo;
    }
}
