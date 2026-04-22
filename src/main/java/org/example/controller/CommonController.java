package org.example.controller;

import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.UUID;

@RestController
@RequestMapping("/common")
public class CommonController {

    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        try {
            String fileName = UUID.randomUUID() + ".jpg";
            String path = request.getServletContext().getRealPath("/uploads/");
            File dir = new File(path);
            if (!dir.exists()) dir.mkdirs();
            file.transferTo(new File(dir, fileName));
            String url = "/uploads/" + fileName;
            return Result.success(url);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("上传失败");
        }
    }
}
