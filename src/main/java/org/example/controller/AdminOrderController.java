package org.example.controller;

import org.example.entity.Order;
import org.example.mapper.OrderMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 管理员订单控制器
 * 提供管理员对订单的查询功能
 */
@RestController
@RequestMapping("/admin/order")
public class AdminOrderController {

    @Resource
    private OrderMapper orderMapper; // 注入订单数据访问层

    // 全平台订单列表（管理员）
    @GetMapping("/list")
    public Result list(
            @RequestParam(required = false) String orderNo,
            @RequestParam(required = false) Integer status
    ) {
        List<Order> list = orderMapper.adminListOrders(orderNo, status);
        return Result.success(list);
    }
}