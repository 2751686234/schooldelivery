package org.example.controller;

import org.example.mapper.UserMapper;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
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
            Map<String, Object> data = userMapper.selectDataOverview(shopId);

            // 自动补充
            data.put("totalGoodsSales", data.get("totalOrder"));
            data.put("repeatRate", 0);
            data.put("trend", userMapper.select7DayTrend(shopId));
            data.put("goodsRank", userMapper.selectGoodsSalesRank(shopId));

            return Result.success(data);
        } catch (Exception e) {
            return Result.error("获取数据失败：" + e.getMessage());
        }
    }
}