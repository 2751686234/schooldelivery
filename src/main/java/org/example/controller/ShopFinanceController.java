package org.example.controller;

import org.example.entity.Order;
import org.example.entity.Shop;
import org.example.mapper.OrderMapper;
import org.example.service.UserShopBindService;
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
import java.util.List;
import java.util.Map;

/**
 * 商店财务控制器，提供商店财务相关的API接口
 */
@RestController
@RequestMapping("/shop/finance")
public class ShopFinanceController {

    @Resource
    private OrderMapper orderMapper; // 订单数据访问对象

    @Resource
    private UserShopBindService userShopBindService; // 用户店铺绑定服务

    /**
     * 获取商店财务概览数据
     * @param userId 用户ID
     * @return 返回包含今日和本月收入、订单数量的结果对象
     */
    @GetMapping("/overview")
    public Result overview(@RequestParam Long userId) {
        try {
            // 获取用户默认店铺
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();

            // 获取今天和本月的起止时间
            LocalDate today = LocalDate.now();
            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

            LocalDate firstDayOfMonth = today.withDayOfMonth(1);
            LocalDateTime startOfMonth = firstDayOfMonth.atStartOfDay();
            LocalDateTime now = LocalDateTime.now();

            // 查询今日和本月的收入、订单数量
            BigDecimal todayIncome = orderMapper.getIncomeByDate(shopId, startOfDay, endOfDay);
            BigDecimal monthIncome = orderMapper.getIncomeByDate(shopId, startOfMonth, now);
            Integer todayOrder = orderMapper.getOrderCountByDate(shopId, startOfDay, endOfDay);
            Integer monthOrder = orderMapper.getOrderCountByDate(shopId, startOfMonth, now);

            // 构建返回结果
            Map<String, Object> map = new HashMap<>();
            map.put("todayIncome", todayIncome == null ? 0 : todayIncome.doubleValue());
            map.put("monthIncome", monthIncome == null ? 0 : monthIncome.doubleValue());
            map.put("todayOrder", todayOrder == null ? 0 : todayOrder);
            map.put("monthOrder", monthOrder == null ? 0 : monthOrder);

            return Result.success(map);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取财务数据失败");
        }
    }

    /**
     * 获取商店财务明细列表
     * @param userId 用户ID
     * @param startDate 开始日期（可选）
     * @param endDate 结束日期（可选）
     * @return 返回财务明细列表
     */
    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        try {
            // 获取用户默认店铺
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();
            List<Order> list;
            // 根据日期范围查询财务明细
            if (startDate != null && endDate != null) {
                list = orderMapper.getFinanceListByDate(shopId, startDate, endDate);
            } else {
                list = orderMapper.getFinanceListAll(shopId);
            }
            return Result.success(list);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取财务明细失败");
        }
    }
}