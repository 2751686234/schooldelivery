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

@RestController
@RequestMapping("/shop/finance")
public class ShopFinanceController {

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private UserShopBindService userShopBindService;

    @GetMapping("/overview")
    public Result overview(@RequestParam Long userId) {
        try {
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();

            LocalDate today = LocalDate.now();
            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

            LocalDate firstDayOfMonth = today.withDayOfMonth(1);
            LocalDateTime startOfMonth = firstDayOfMonth.atStartOfDay();
            LocalDateTime now = LocalDateTime.now();

            BigDecimal todayIncome = orderMapper.getIncomeByDate(shopId, startOfDay, endOfDay);
            BigDecimal monthIncome = orderMapper.getIncomeByDate(shopId, startOfMonth, now);
            Integer todayOrder = orderMapper.getOrderCountByDate(shopId, startOfDay, endOfDay);
            Integer monthOrder = orderMapper.getOrderCountByDate(shopId, startOfMonth, now);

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

    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        try {
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();
            List<Order> list;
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