package org.example.controller;
import org.example.entity.Notice;
import org.example.mapper.NoticeMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;

/**
 * 通知控制器类
 * 处理与通知相关的HTTP请求
 */
@RestController
@RequestMapping("/notice")
public class NoticeController {

    @Resource
    NoticeMapper noticeMapper;

    /**
     * 获取通知列表（所有）
     */
    @GetMapping("/list")
    public Result list() {
        return Result.success(noticeMapper.list());
    }

    /**
     * 按类型获取通知（用户端用）
     * type: 1-轮播图 2-公告 3-活动
     */
    @GetMapping("/listByType")
    public Result listByType(@RequestParam Integer type) {
        List<Notice> list = noticeMapper.listByType(type);
        return Result.success(list);
    }
}