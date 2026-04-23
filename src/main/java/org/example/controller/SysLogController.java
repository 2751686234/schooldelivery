package org.example.controller;

import org.example.mapper.SysLogMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/log")
public class SysLogController {

    @Resource
    private SysLogMapper sysLogMapper;

    @GetMapping("/list")
    public Result list() {
        List<Map<String, Object>> list = sysLogMapper.list();
        return Result.success(list);
    }
}