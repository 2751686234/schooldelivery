package org.example.controller;

import org.example.entity.Shop;
import org.example.mapper.ShopMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 店铺控制器，处理店铺相关的HTTP请求
 * 提供店铺的查询、添加和状态修改等功能
 */
@RestController
@RequestMapping("/shop")
public class ShopController {
    @Resource
    ShopMapper shopMapper;

    // 查询店铺列表（支持搜索，只返回营业中的店铺）
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) String key) {
        try {
            List<Shop> allShops;

            if (key != null && !key.trim().isEmpty()) {
                // 有关键词 → 按名称模糊搜索
                allShops = shopMapper.listByKey(key.trim());
            } else {
                // 无关键词 → 返回所有店铺
                allShops = shopMapper.list();
            }

            // 只返回 status=1（营业中）的店铺
            List<Shop> openShops = allShops.stream()
                    .filter(shop -> shop.getStatus() != null && shop.getStatus() == 1)
                    .collect(Collectors.toList());

            return Result.success(openShops);
        } catch (Exception e) {
            return Result.error("查询店铺列表失败：" + e.getMessage());
        }
    }

    // 添加店铺
    @PostMapping("/add")
    public Result add(@RequestBody Shop shop) {
        try {
            if (shop.getName() == null || shop.getLng() == null || shop.getLat() == null) {
                return Result.error("参数错误：店铺名称、经度、纬度不能为空");
            }
            shopMapper.insert(shop);
            return Result.success();
        } catch (Exception e) {
            return Result.error("添加店铺失败：" + e.getMessage());
        }
    }

    // 修改店铺状态（营业/歇业）
    @PostMapping("/updateStatus")
    public Result updateStatus(Long id, Integer status) {
        try {
            if (id == null || status == null || (status != 1 && status != 2)) {
                return Result.error("参数错误：店铺ID不能为空，状态只能是1（营业）或2（歇业）");
            }
            shopMapper.updateStatus(id, status);
            return Result.success();
        } catch (Exception e) {
            return Result.error("修改店铺状态失败：" + e.getMessage());
        }
    }
}