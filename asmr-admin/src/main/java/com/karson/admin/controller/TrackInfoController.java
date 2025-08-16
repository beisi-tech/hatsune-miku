package com.karson.admin.controller;

import com.karson.common.model.UploadFile;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.FileRequest;
import com.karson.common.request.TrackRequest;
import com.karson.common.response.CommonResult;
import com.karson.service.service.ISimilarityService;
import com.karson.service.service.TrackInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/track")
@Tag(name = "声音管理接口")
public class TrackInfoController {
    @Autowired
    private TrackInfoService trackInfoService;
    @Autowired
    private ISimilarityService similarityService;
    @Operation(summary = "声音新增")
    @PostMapping("/add")
    public CommonResult<String> add(@RequestBody @Validated List<TrackRequest> trackRequest) {
        Boolean save = trackInfoService.saveAlbumInfo(trackRequest);
        return save?CommonResult.success():CommonResult.failed("表单提交失败，请检查是否全部重复提交");
    }
    @Operation(summary = "音频附件信息上传")
    @PostMapping("/upload/explain/{albumId}")
    public CommonResult<String> uploadExplain(@PathVariable("albumId") Integer albumId, @RequestBody @Validated List<FileRequest> files) throws Exception {
        Boolean upload = similarityService.uploadExplain(albumId,files);
        return upload?CommonResult.success():CommonResult.failed();
    }
}
