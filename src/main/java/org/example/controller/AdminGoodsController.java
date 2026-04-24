package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.entity.Goods;
import org.example.entity.Shop;
import org.example.mapper.GoodsMapper;
import org.example.mapper.ShopMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理端商品控制器
 * 提供商品列表查询、上下架和删除功能
 */
@RestController
@RequestMapping("/admin/goods")
public class AdminGoodsController {

    @Resource
    GoodsMapper goodsMapper;  // 商品数据访问对象

    @Resource
    ShopMapper shopMapper;   // 店铺数据访问对象

    // 列表 + 搜索
    @GetMapping("/list")
    public Result list(String key) {
        LambdaQueryWrapper<Goods> wrapper = new LambdaQueryWrapper<>();

        if (key != null && !key.isEmpty()) {
            wrapper.like(Goods::getName, key);
        }

        List<Goods> goodsList = goodsMapper.selectList(wrapper);
        List<Map<String, Object>> result = new ArrayList<>();
        List<Shop> allShops = shopMapper.list();

        for (Goods g : goodsList) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", g.getId());
            map.put("name", g.getName());
            map.put("price", g.getPrice());
            map.put("status", g.getStatus());
            map.put("img", g.getImg());

            String shopName = "无";
            for (Shop shop : allShops) {
                if (shop.getId().equals(g.getShopId())) {
                    shopName = shop.getName();
                    break;
                }
            }
            map.put("shopName", shopName);
            result.add(map);
        }

        return Result.success(result);
    }

    // 上下架
    @PostMapping("/updateStatus")
    public Result updateStatus(@RequestBody Goods goods) {
        goodsMapper.updateById(goods);
        return Result.success();
    }

    // 删除
    @PostMapping("/delete")
    public Result delete(@RequestBody Goods goods) {
        goodsMapper.deleteById(goods.getId());
        return Result.success();
    }
}