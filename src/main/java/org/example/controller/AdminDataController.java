package org.example.controller;

import org.example.mapper.GoodsMapper;
import org.example.mapper.OrderMapper;
import org.example.mapper.UserMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/data")
public class AdminDataController {

    @Resource
    private UserMapper userMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private GoodsMapper goodsMapper;

    // 平台数据总览
    @GetMapping("/dashboard")
    public Result dashboard() {
        int userTotal = userMapper.countAll();
        int shopTotal = userMapper.countShop();
        int orderTotal = orderMapper.countAll();
        double monthAmount = orderMapper.adminMonthAmount().doubleValue();

        Map<String, Object> map = new HashMap<>();
        map.put("userTotal", userTotal);
        map.put("shopTotal", shopTotal);
        map.put("orderTotal", orderTotal);
        map.put("monthAmount", monthAmount);
        return Result.success(map);
    }

    // 商品销量 TOP10
    @GetMapping("/goodsTop")
    public Result goodsTop() {
        return Result.success(goodsMapper.adminGoodsTop10());
    }
    @GetMapping("/7day")
    public Result day7() {
        return Result.success(orderMapper.admin7DayTrend());
    }
}