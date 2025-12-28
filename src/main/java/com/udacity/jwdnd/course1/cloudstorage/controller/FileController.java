package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.fileupload.FileUploadException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;

/**
 * @author Steve Tchatchouang
 */
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/file")
@Controller
public class FileController {
    private final FileService fileService;

    @PostMapping
    public String uploadFile(@RequestParam("fileUpload") MultipartFile file, Authentication authentication, Model model) throws IOException {
        try {
            fileService.uploadFile(file, authentication);
            model.addAttribute("success", "File uploaded successfully");
        } catch (FileUploadException e) {
            log.error(e.getMessage());
            model.addAttribute("error", e.getMessage());
        } catch (FileAlreadyExistsException e) {
            log.error(e.getMessage());
            model.addAttribute("errorMessage", "File with name " + e.getFile() + " already exists!");
        }
        return "result";
    }

    @GetMapping
    public ResponseEntity<StreamingResponseBody> downloadFile(@RequestParam("id") Integer fileId) {
        var file = fileService.getFile(fileId);
        if (file != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + file.getFilename() + "\"")
                    .body(outputStream -> outputStream.write(file.getFileData()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/delete")
    public String deleteFile(@RequestParam("id") Integer fileId, Model model) {
        fileService.deleteFile(fileId);
        return "redirect:/home?#nav-files";
    }
}
