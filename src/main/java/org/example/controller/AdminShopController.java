package org.example.controller;

import org.example.entity.Shop;
import org.example.mapper.ShopMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/shop")
public class AdminShopController {

    @Resource
    private ShopMapper shopMapper;

    // 列表 + 搜索
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) String key) {
        List<Shop> list;
        if (key == null || key.isEmpty()) {
            list = shopMapper.list();
        } else {
            list = shopMapper.listByKey(key);
        }
        return Result.success(list);
    }

    // 新增 + 编辑
    @PostMapping("/save")
    public Result save(@RequestBody Shop shop) {
        if (shop.getId() == null) {
            shopMapper.insert(shop);
        } else {
            shopMapper.update(shop);
        }
        return Result.success();
    }

    // 营业/停业
    @PostMapping("/updateStatus")
    public Result updateStatus(@RequestBody Shop shop) {
        shopMapper.updateStatus(shop.getId(), shop.getStatus());
        return Result.success();
    }

    // 删除
    @PostMapping("/delete")
    public Result delete(@RequestBody Shop shop) {
        shopMapper.delete(shop.getId());
        return Result.success();
    }
}