package org.example.controller;

import org.example.mapper.SysConfigMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Map;

/**
 * 系统配置控制器
 * 处理系统配置相关的HTTP请求
 */
@RestController
@RequestMapping("/admin/config")
public class SysConfigController {

    @Resource
    private SysConfigMapper sysConfigMapper; // 系统配置数据访问层

    /**
     * 获取系统配置信息
     * @return 返回系统配置数据
     */
    @GetMapping("/get")
    public Result get() {
        return Result.success(sysConfigMapper.getConfig());
    }

    /**
     * 保存系统配置信息
     * @param map 包含配置信息的键值对集合
     * @return 返回保存结果
     */
    @PostMapping("/save")
    public Result save(@RequestBody Map<String, Object> map) {
        sysConfigMapper.updateConfig(map);
        return Result.success("保存成功");
    }
}