package org.example.controller;
import org.example.mapper.NoticeMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
@RestController
@RequestMapping("/notice")
public class NoticeController {
    @Resource NoticeMapper noticeMapper;
    @GetMapping("/list") public Result list() { return Result.success(noticeMapper.list()); }
}