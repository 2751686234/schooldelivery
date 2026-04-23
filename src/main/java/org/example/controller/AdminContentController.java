package org.example.controller;

import org.example.entity.Notice;
import org.example.mapper.NoticeMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/content")
public class AdminContentController {

    @Resource
    private NoticeMapper noticeMapper;

    @GetMapping("/list")
    public Result list() {
        List<Notice> list = noticeMapper.list();
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Notice notice) {
        noticeMapper.insert(notice);
        return Result.success();
    }

    @PostMapping("/update")
    public Result update(@RequestBody Notice notice) {
        noticeMapper.update(notice);
        return Result.success();
    }

    @GetMapping("/delete")
    public Result delete(Long id) {
        noticeMapper.delete(id);
        return Result.success();
    }
}