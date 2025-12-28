package com.udacity.jwdnd.course1.cloudstorage.model;

import lombok.Data;

/**
 * @author Steve Tchatchouang
 */
@Data
public class File {
    private Integer fileId;
    private String filename;
    private String contentType;
    private String fileSize;
    private Integer userId;
    private byte[] fileData;
}
