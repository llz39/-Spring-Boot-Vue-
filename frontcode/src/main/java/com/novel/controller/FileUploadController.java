package com.novel.controller;


import com.novel.pojo.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/novel")
public class FileUploadController {

    @PostMapping("/uploadCover")
    public Result<String> uploadCover(@RequestParam("file") MultipartFile file) {

        String originalfileName = file.getOriginalFilename();
        String fileName = UUID.randomUUID() +originalfileName.substring(originalfileName.lastIndexOf("."));
        try {
            file.transferTo(new File("E:\\novel\\src\\main\\resources\\static\\upload\\"+fileName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return Result.success(fileName);
    }

    @PostMapping("/uploadAvatar")
    public Result<String> uploadAvatar(@RequestParam("file") MultipartFile file) {
        String originalFileName = file.getOriginalFilename();
        String fileName = UUID.randomUUID() +
                originalFileName.substring(originalFileName.lastIndexOf("."));

        try {
            Path uploadPath = Paths.get("E:/novel/src/main/resources/static/upload/");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            file.transferTo(uploadPath.resolve(fileName));
        } catch (IOException e) {
            return Result.fail("头像上传失败");
        }
        return Result.success(fileName);
    }

}
