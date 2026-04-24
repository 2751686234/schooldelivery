package org.example.controller;

import org.example.util.Result;
import org.example.mapper.AdminMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 管理员控制器
 * 处理管理员首页相关的请求
 */
@RestController
@RequestMapping("/admin/home")
public class AdminController {

    // 注入AdminMapper，用于数据库操作
    @Resource
    AdminMapper adminMapper;

    /**
     * 获取首页统计数据
     * @return 返回包含各类统计数据的Result对象
     * 包含用户数、店铺数、商品数和今日订单数
     */
    @GetMapping("/stats")
    public Result stats() {
        // 创建一个Map用于存储统计数据
        Map<String, Object> map = new HashMap<>();

        // 向Map中添加各类统计数据
        map.put("userCount", adminMapper.getUserCount());        // 用户总数
        map.put("shopCount", adminMapper.getShopCount());        // 店铺总数
        map.put("goodsCount", adminMapper.getGoodsCount());      // 商品总数
        map.put("todayOrderCount", adminMapper.getTodayOrderCount()); // 今日订单数
        // 返回成功结果，包含统计数据
        return Result.success(map);
    }
}