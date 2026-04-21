package org.example.controller;

import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class FileController {

    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) {
        try {
            // 最稳定的路径：项目根目录 / upload
            String path = System.getProperty("user.dir") + "/upload/";
            File dir = new File(path);
            if (!dir.exists()) dir.mkdirs();

            // 文件名
            String originalFilename = file.getOriginalFilename();
            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            String filename = UUID.randomUUID() + ext;
            File newFile = new File(dir, filename);

            // 保存
            file.transferTo(newFile);

            // 返回可访问地址
            String url = "http://localhost:8080/upload/" + filename;
            return Result.success(url);

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("上传失败");
        }
    }
}