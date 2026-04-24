package org.example.controller;

import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.UUID;

/**
 * 通用控制器类，处理通用请求
 */
@RestController
@RequestMapping("/common")
public class CommonController {

    /**
     * 处理文件上传请求
     * @param file 上传的文件，通过MultipartFile接收
     * @param request HTTP请求对象，用于获取服务器上下文路径
     * @return 返回上传结果，包含成功时的文件访问路径或失败时的错误信息
     */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        try {
            // 生成唯一文件名，使用UUID并添加.jpg后缀
            String fileName = UUID.randomUUID() + ".jpg";
            // 获取服务器上uploads目录的绝对路径
            String path = request.getServletContext().getRealPath("/uploads/");
            // 创建文件对象，表示uploads目录
            File dir = new File(path);
            // 如果目录不存在，则创建目录
            if (!dir.exists()) dir.mkdirs();
            // 将上传的文件保存到指定目录
            file.transferTo(new File(dir, fileName));
            // 构建文件的访问URL路径
            String url = "/uploads/" + fileName;
            // 返回成功结果，包含文件访问URL
            return Result.success(url);
        } catch (Exception e) {
            // 打印异常堆栈信息
            e.printStackTrace();
            // 返回失败结果，包含错误信息
            return Result.error("上传失败");
        }
    }
}
