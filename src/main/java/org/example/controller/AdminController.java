package org.example.controller;

import org.example.util.Result;
import org.example.mapper.AdminMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/home")
public class AdminController {

    @Resource
    AdminMapper adminMapper;

    @GetMapping("/stats")
    public Result stats() {
        Map<String, Object> map = new HashMap<>();
        map.put("userCount", adminMapper.getUserCount());
        map.put("shopCount", adminMapper.getShopCount());
        map.put("goodsCount", adminMapper.getGoodsCount());
        map.put("todayOrderCount", adminMapper.getTodayOrderCount());
        return Result.success(map);
    }
}