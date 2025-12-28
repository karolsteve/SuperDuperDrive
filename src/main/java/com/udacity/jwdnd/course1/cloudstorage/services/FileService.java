package com.udacity.jwdnd.course1.cloudstorage.services;

import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.mapper.FileMapper;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.fileupload.FileUploadException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.util.List;

/**
 * @author Steve Tchatchouang
 */
@Service
@RequiredArgsConstructor
public class FileService {
    private final UserService userService;
    private final FileMapper fileMapper;

    public void uploadFile(MultipartFile multipartFile, Authentication authentication) throws IOException {
        if(multipartFile.isEmpty()){
            throw new FileUploadException("File is empty");
        }
        String originalFilename = multipartFile.getOriginalFilename();
        if(fileMapper.getFileByFilename(originalFilename) != null) {
            throw new FileAlreadyExistsException(originalFilename);
        }

        var file = new File();
        file.setFileData(multipartFile.getBytes());
        file.setFilename(originalFilename);
        file.setFileSize(String.valueOf(multipartFile.getSize()));
        file.setContentType(multipartFile.getContentType());
        file.setUserId(userService.getUserId(authentication.getName()));
        fileMapper.insertFile(file);
    }

    public File getFile(Integer fileId) {
        return fileMapper.getFile(fileId);
    }

    public void deleteFile(Integer fileId) {
        fileMapper.deleFile(fileId);
    }

    public List<File> getUserFiles(Authentication authentication) {
        return fileMapper.getUserFiles(userService.getUserId(authentication.getName()));
    }
}
