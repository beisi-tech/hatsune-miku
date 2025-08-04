package com.karson.service.service;

import com.karson.common.vo.FileAlbumResultVo;
import com.karson.common.vo.FileResultVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface UploadService {
    FileAlbumResultVo fileUpload(MultipartFile multipart, String model, Integer pid) throws IOException;

    FileResultVo imageUpload(MultipartFile multipart);
}
