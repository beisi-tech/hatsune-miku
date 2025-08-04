package com.karson.admin.controller;

import com.karson.common.response.CommonResult;
import com.karson.common.vo.FileAlbumResultVo;
import com.karson.common.vo.FileResultVo;
import com.karson.service.service.UploadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
@RestController
@RequestMapping("api/upload")
@Tag(name = "上传接口")
public class UploadController {

    @Autowired
    private UploadService uploadService;

    @Operation(description = "文件上传")
    @PostMapping("/file")
    public CommonResult<FileAlbumResultVo> file(@Parameter(description = "上传的文件", required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
                                               @RequestPart("multipart")MultipartFile multipart,
                                                @RequestParam(value = "model") String model,
                                                @RequestParam(value = "pid") Integer pid) throws IOException {
        return CommonResult.success(uploadService.fileUpload(multipart, model, pid));
    }

    @Operation(
            summary = "图片上传",
            description = "上传图片到指定模块和分类"
    )
    @PostMapping(value = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public CommonResult<FileResultVo> image(
            @Parameter(description = "上传的图片文件")
            @RequestPart("multipart") MultipartFile multipart) throws IOException {
        return CommonResult.success(uploadService.imageUpload(multipart));
    }
}
