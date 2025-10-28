package com.karson.service.service;

import com.karson.common.dto.FileItemDTO;
import com.karson.common.response.TrackResponse;
import com.karson.common.vo.FileAlbumResultVo;
import com.karson.common.vo.FileResultVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UploadService {
    FileAlbumResultVo fileUpload(MultipartFile multipart, String model, Integer pid) throws IOException;

    FileResultVo imageUpload(MultipartFile multipart);

    List<TrackResponse> groupedFiles(List<FileItemDTO> uploadFileList, Integer albumId);
}
