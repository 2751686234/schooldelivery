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
@RequestMapping("/shop/finance")
public class ShopFinanceController {
    @Resource
    UserMapper userMapper; // 👈 加上这个

    @Resource
    UserShopBindService userShopBindService;

    @GetMapping("/overview")
    public Result overview(@RequestParam Long userId) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        Map<String, Object> map = userMapper.selectFinanceOverview(shopId);
        return Result.success(map);
    }
}