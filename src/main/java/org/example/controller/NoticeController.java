package org.example.controller;
import org.example.mapper.NoticeMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
/**
 * 通知控制器类
 * 处理与通知相关的HTTP请求
 */
@RestController
@RequestMapping("/notice")
public class NoticeController {
    // 使用@Resource注解注入NoticeMapper接口
    @Resource NoticeMapper noticeMapper;
    /**
     * 获取通知列表
     * 处理GET请求，路径为/notice/list
     * @return 返回包含通知列表的Result对象
     */
    @GetMapping("/list") public Result list() { return Result.success(noticeMapper.list()); }
}