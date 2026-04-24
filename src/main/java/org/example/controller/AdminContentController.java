package org.example.controller;

import org.example.entity.Notice;
import org.example.mapper.NoticeMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
 * 管理端内容控制器
 * 处理公告相关的前后端交互请求
 */
@RestController
@RequestMapping("/admin/content")
public class AdminContentController {

    @Resource
    private NoticeMapper noticeMapper; // 注入公告数据访问层

    /**
     * 获取公告列表
     * @return 返回所有公告数据
     */
    @GetMapping("/list")
    public Result list() {
        List<Notice> list = noticeMapper.list();
        return Result.success(list);
    }

    /**
     * 添加新公告
     * @param notice 前端传递的公告对象
     * @return 返回操作结果
     */
    @PostMapping("/add")
    public Result add(@RequestBody Notice notice) {
        noticeMapper.insert(notice);
        return Result.success();
    }

    /**
     * 更新公告信息
     * @param notice 前端传递的更新后的公告对象
     * @return 返回操作结果
     */
    @PostMapping("/update")
    public Result update(@RequestBody Notice notice) {
        noticeMapper.update(notice);
        return Result.success();
    }

    /**
     * 删除指定公告
     * @param id 要删除的公告ID
     * @return 返回操作结果
     */
    @GetMapping("/delete")
    public Result delete(Long id) {
        noticeMapper.delete(id);
        return Result.success();
    }
}