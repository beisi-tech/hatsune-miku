package com.karson.common.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ZKS
 */
@Data
public class FileItemDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String fileName;
    private String coreName;
    private String fileUrl;
    private String fileSize;
    private String fileId;
}
