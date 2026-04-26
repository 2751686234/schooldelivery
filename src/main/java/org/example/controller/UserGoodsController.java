package org.example.controller;

import org.example.entity.Goods;
import org.example.service.GoodsService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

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
     * 只返回【上架状态 status=1】的商品
     * @param shopId 店铺ID，通过请求参数传递
     * @return 返回操作结果，包含商品列表数据
     */
    @GetMapping("/shop")
    public Result getByShop(@RequestParam Long shopId) {
        // 1. 获取该店铺所有商品
        List<Goods> allGoods = goodsService.getGoodsByShopId(shopId);

        // 2. 只保留上架的商品
        List<Goods> showList = allGoods.stream()
                .filter(goods -> goods.getStatus() != null && goods.getStatus() == 1)
                .collect(Collectors.toList());

        return Result.success(showList);
    }
}