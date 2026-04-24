package org.example.controller;

import org.example.service.GoodsService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

/**
 * 用户商品控制器
 * 处理与用户商品相关的HTTP请求
 */
@RestController
@RequestMapping("/user/goods")
public class UserGoodsController {

    @Resource
    private GoodsService goodsService;

    /**
     * 根据店铺ID获取商品列表
     * @param shopId 店铺ID，通过请求参数传递
     * @return 返回操作结果，包含商品列表数据
     */
    @GetMapping("/shop")
    public Result getByShop(@RequestParam Long shopId) {
        return Result.success(goodsService.getGoodsByShopId(shopId));
    }
}