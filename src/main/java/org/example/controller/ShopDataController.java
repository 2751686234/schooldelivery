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

/**
 * 商店数据控制器
 * 提供商店相关的数据统计和查询接口
 */
@RestController
@RequestMapping("/shop/data")
public class ShopDataController {
    // 注入用户数据访问层
    @Resource
    UserMapper userMapper;

    // 注入用户商店绑定服务
    @Resource
    UserShopBindService userShopBindService;

    /**
     * 获取商店数据概览
     * @param userId 用户ID
     * @param dateType 日期类型，默认为"month"
     * @return 返回包含商店各类统计数据的Result对象
     */
    @GetMapping("/overview")
    public Result dataOverview(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "month") String dateType
    ) {
        try {
            // 获取用户默认的商店ID
            Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
            // 查询商店基本数据概览
            Map<String, Object> data = userMapper.selectDataOverview(shopId);

            // 商品销量 = 订单总数
            data.put("totalGoodsSales", data.get("totalOrder"));

            // 图表 + 排行
            data.put("trend", userMapper.select7DayTrend(shopId));
            data.put("goodsRank", userMapper.selectGoodsSalesRank(shopId));

            return Result.success(data);
        } catch (Exception e) {
            return Result.error("获取数据失败");
        }
    }
}