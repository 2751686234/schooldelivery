package org.example.controller;

import org.example.mapper.SysLogMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 系统日志控制器
 * 提供系统日志相关的RESTful API接口
 */
@RestController
@RequestMapping("/admin/log")
public class SysLogController {

    /**
     * 系统日志数据访问层
     * 用于与数据库交互，获取系统日志数据
     */
    @Resource
    private SysLogMapper sysLogMapper;

    /**
     * 获取系统日志列表接口
     * GET请求 /admin/log/list
     *
     * @return 返回Result对象，包含系统日志列表数据
     */
    @GetMapping("/list")
    public Result list() {
        // 调用数据访问层方法获取系统日志列表
        List<Map<String, Object>> list = sysLogMapper.list();
        // 返回成功响应，包含日志列表数据
        return Result.success(list);
    }
}