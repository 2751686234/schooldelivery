package org.example.controller;

import org.example.entity.Goods;
import org.example.service.GoodsService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/goods")
public class ShopAdminController {

    @Resource
    private GoodsService goodsService;

    // 商品列表
    @GetMapping("/list")
    public Result list() {
        List<Goods> list = goodsService.list();
        return Result.success(list);
    }

    // 新增商品
    @PostMapping("/add")
    public Result add(@RequestBody Goods goods) {
        goodsService.save(goods);
        return Result.success();
    }

    // 编辑商品
    @PostMapping("/update")
    public Result update(@RequestBody Goods goods) {
        goodsService.updateById(goods);
        return Result.success();
    }

    // 删除商品
    @GetMapping("/delete")
    public Result delete(Integer id) {
        goodsService.removeById(id);
        return Result.success();
    }

    // 上下架
    @GetMapping("/status")
    public Result status(Integer id) {
        Goods goods = goodsService.getById(id);
        goods.setStatus(goods.getStatus() == 1 ? 0 : 1);
        goodsService.updateById(goods);
        return Result.success();
    }
}