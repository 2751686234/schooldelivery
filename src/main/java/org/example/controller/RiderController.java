package org.example.controller;

import org.example.entity.Order;
import org.example.mapper.OrderMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 骑手控制器类，处理与骑手相关的HTTP请求
 */
@RestController
@RequestMapping("/rider")
public class RiderController {

    @Resource
    OrderMapper orderMapper; // 订单数据访问对象

    // 1. 获取所有可接订单（status=1）
    @GetMapping("/waitOrders")
    public Result waitOrders() {
        List<Order> list = orderMapper.listRiderWaitOrders();
        return Result.success(list);
    }

    // 2. 骑手接单
    @PostMapping("/takeOrder")
    public Result takeOrder(@RequestBody Map<String, Long> map) {
        Long orderId = map.get("orderId");
        Long riderId = map.get("riderId");
        int rows = orderMapper.riderTakeOrder(orderId, riderId);
        if (rows > 0) {
            return Result.success("接单成功");
        } else {
            return Result.error("接单失败，订单可能已被抢走");
        }
    }

    // 3. 骑手工作台统计
    @GetMapping("/overview")
    public Result overview(@RequestParam Long riderId) {
        int todayCount = orderMapper.countTodayOrders(riderId);
        int totalCount = orderMapper.countTotalOrders(riderId);
        BigDecimal todayIncome = orderMapper.sumTodayIncome(riderId);
        BigDecimal totalIncome = orderMapper.sumTotalIncome(riderId);

        Map<String, Object> map = new HashMap<>();
        map.put("today", todayCount);
        map.put("total", totalCount);
        map.put("income", todayIncome);
        map.put("totalIncome", totalIncome);
        return Result.success(map);
    }

    //  4. 【我的配送订单】
    @GetMapping("/myOrders")
    public Result myOrders(@RequestParam Long riderId) {
        List<Order> list = orderMapper.listMyRiderOrders(riderId);
        return Result.success(list);
    }

    // 5. 【送达订单】
    @PostMapping("/completeOrder")
    public Result completeOrder(@RequestBody Map<String, Long> map) {
        Long orderId = map.get("orderId");
        orderMapper.updateStatus(orderId, 4);
        return Result.success("订单已完成");
    }
}