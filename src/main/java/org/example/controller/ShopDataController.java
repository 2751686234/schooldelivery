package org.example.controller;

import org.example.mapper.UserMapper;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/shop/data")
public class ShopDataController {

    @Resource
    UserMapper userMapper;

    @Resource
    UserShopBindService userShopBindService;

    @GetMapping("/overview")
    public Result dataOverview(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "month") String dateType
    ) {
        try {
            Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();

            // ===================== 时间范围筛选 =====================
            LocalDateTime now = LocalDateTime.now();
            LocalDate today = LocalDate.now();
            LocalDateTime startTime = null;

            switch (dateType) {
                case "today":
                    startTime = today.atStartOfDay();
                    break;
                case "week":
                    startTime = today.with(java.time.DayOfWeek.MONDAY).atStartOfDay();
                    break;
                case "month":
                    startTime = today.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
                    break;
                case "year":
                    startTime = today.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay();
                    break;
                default:
                    startTime = today.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
            }

            Map<String, Object> params = new HashMap<>();
            params.put("shopId", shopId);
            params.put("startTime", startTime);
            params.put("endTime", now);

            // 调用带时间范围的统计
            Map<String, Object> data = userMapper.selectDataOverviewByDate(params);

            data.put("totalGoodsSales", data.get("totalOrder"));
            data.put("trend", userMapper.select7DayTrend(shopId));
            data.put("goodsRank", userMapper.selectGoodsSalesRank(shopId));

            return Result.success(data);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取数据失败");
        }
    }
}