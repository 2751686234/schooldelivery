package org.example.controller;

import org.example.mapper.OrderMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 管理员财务控制器
 * 处理管理员端的财务相关请求
 */
@RestController
@RequestMapping("/admin/finance")
public class AdminFinanceController {

    @Resource
    private OrderMapper orderMapper;  // 订单数据访问层，用于处理订单相关的数据库操作

    // 平台概况：今日、本月、总营收
    @GetMapping("/overview")
    public Result overview() {
        BigDecimal today = orderMapper.adminTodayAmount();
        BigDecimal month = orderMapper.adminMonthAmount();

        // 修复：用 HashMap 代替 Map.of()，兼容所有 JDK
        Map<String, Object> map = new HashMap<>();
        map.put("todayAmount", today);
        map.put("monthAmount", month);

        return Result.success(map);
    }

    // 按日期范围查询统计
    @GetMapping("/statistic")
    public Result statistic(
            @RequestParam String startDate,
            @RequestParam String endDate
    ) {
        LocalDateTime start = LocalDate.parse(startDate).atStartOfDay();
        LocalDateTime end = LocalDate.parse(endDate).atTime(LocalTime.MAX);

        Map<String, Object> data = orderMapper.adminFinanceStatistic(start, end);
        return Result.success(data);
    }
}