package com.karson.admin;

import com.karson.common.enums.AgeRating;
import com.karson.common.request.AlbumRequest;
import com.karson.service.service.AlbumInfoService;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
@Log4j2
@SpringBootTest
public class AlbumBatchInsertTest {

    @Autowired
    private AlbumInfoService albumInfoService;

    private final Random random = new Random();

    private static final List<String> COVER_POOL = Arrays.asList(
            "http://192.168.45.132:9001/audio/images/20250925/ebf454fcce9d3b966cb6175545c9f6a0.png",
            "http://192.168.45.132:9001/audio/images/20250925/71497e9456457c902e3e54a595b267b1.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/541ec8d2ce4069a7b9f68b3b2672b44a.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/339aa1c6bf2c1460b42eacc416beb65e.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/1a8696036018187362ff85b572d3a61d.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/4f9b6b7c362294e9a93243ddcec7ded2.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/ad7b21a36e3e305645bb91742ac744ca.jpg",
            "http://192.168.45.132:9001/audio/images/20250925/b3950de3cc5f7a162a45e1019c4cc729.jpg"
    );

    private static final String[] PREFIX = {"深夜", "午后", "孤独", "夏日", "迷雾", "星空", "微光", "雨季"};
    private static final String[] SUFFIX = {"旋律", "物语", "心声", "记忆", "回响", "旅途", "片刻", "呢喃"};

    @Test
    public void completableFutureInsertTest() throws Exception {
        int threadCount = 10;          // 开几个线程
        int insertPerThread = 3500;    // 每个线程要插入多少条

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        List<CompletableFuture<Integer>> futures = new ArrayList<>();

        for (int t = 0; t < threadCount; t++) {
            final int threadIndex = t;

            CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
                int successCount = 0;

                for (int i = 1; i <= insertPerThread; i++) {
                    AlbumRequest album = new AlbumRequest();

                    // 随机标题
                    String title = PREFIX[random.nextInt(PREFIX.length)] +
                            SUFFIX[random.nextInt(SUFFIX.length)];
                    album.setAlbumTitle(title);

                    // RJ 号保证唯一
                    album.setRjCode("RJ" + (100000 + threadIndex * insertPerThread + i));

                    // 社团
                    album.setCircleId(random.nextInt(2) + 9);

                    // 作者
                    album.setAuthorId(randomPickRange(10, 14, random.nextInt(3) + 1));

                    // 标签
                    album.setTags(randomPickRange(37, 101, random.nextInt(20) + 1));

                    // 年龄分级
                    album.setAgeRating(AgeRating.ALL);

                    // 封面
                    album.setCoverUrl(COVER_POOL.get(random.nextInt(COVER_POOL.size())));

                    try {
                        albumInfoService.saveAlbumInfo(album);
                        successCount++;
                    } catch (Exception e) {
                        System.err.printf("线程 %d 插入第 %d 条失败: %s%n",
                                threadIndex, i, e.getMessage());
                    }
                }

                System.out.printf("线程 %d 完成，成功插入 %d 条%n", threadIndex, successCount);
                return successCount;
            }, executor);

            futures.add(future);
        }

        // 等待所有线程完成
        CompletableFuture<Void> allDone = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
        allDone.join();

        int total = futures.stream().mapToInt(CompletableFuture::join).sum();
        System.out.println("全部线程完成，总成功数 = " + total);

        executor.shutdown();
    }

    private List<Integer> randomPickRange(int start, int end, int n) {
        List<Integer> range = IntStream.rangeClosed(start, end).boxed().collect(Collectors.toList());
        Collections.shuffle(range, random);
        return range.subList(0, n);
    }
    @Test
    public void getHotRankTest(){
        long start = System.currentTimeMillis();
        LocalDateTime startTime = LocalDateTime.now();
        log.info("【HotValue定时任务】开始执行：{}", startTime);

        try {
            albumInfoService.calculateHotValue();
            long end = System.currentTimeMillis();
            LocalDateTime endTime = LocalDateTime.now();
            log.info("【HotValue定时任务】执行结束：{}，耗时：{} ms", endTime, (end - start));
        } catch (Exception e) {
            log.error("【HotValue定时任务】执行异常：", e);
        }

    }
}
