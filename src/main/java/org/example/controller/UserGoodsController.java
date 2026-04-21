package org.example.controller;

import org.example.service.GoodsService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/user/goods")
public class UserGoodsController {

    @Resource
    private GoodsService goodsService;

    @GetMapping("/shop")
    public Result getByShop(@RequestParam Long shopId) {
        return Result.success(goodsService.getGoodsByShopId(shopId));
    }
}