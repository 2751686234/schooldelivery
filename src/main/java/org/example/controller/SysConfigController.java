package org.example.controller;

import org.example.mapper.SysConfigMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/admin/config")
public class SysConfigController {

    @Resource
    private SysConfigMapper sysConfigMapper;

    @GetMapping("/get")
    public Result get() {
        return Result.success(sysConfigMapper.getConfig());
    }

    @PostMapping("/save")
    public Result save(@RequestBody Map<String, Object> map) {
        sysConfigMapper.updateConfig(map);
        return Result.success("保存成功");
    }
}