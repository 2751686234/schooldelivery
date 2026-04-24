package org.example.controller;

import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

/**
 * 文件控制器类
 * 处理文件上传相关的HTTP请求
 */
@RestController
@RequestMapping("/file")
public class FileController {

    /**
     * 处理文件上传请求
     * @param file 上传的文件，通过@RequestParam接收名为"file"的MultipartFile
     * @return 返回Result对象，包含上传成功后的文件访问URL或错误信息
     */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) {
        try {
            // 最稳定的路径：项目根目录 / upload
            // 使用系统用户目录作为基础路径，确保文件保存在项目固定位置
            String path = System.getProperty("user.dir") + "/upload/";
            File dir = new File(path);
            // 检查目录是否存在，不存在则创建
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