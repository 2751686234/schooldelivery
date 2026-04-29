package org.example.controller;

import org.example.entity.Shop;
import org.example.mapper.ShopMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 店铺控制器，处理店铺相关的HTTP请求
 * 提供店铺的查询、添加和状态修改等功能
 */
@RestController
@RequestMapping("/shop")
public class ShopController {
    @Resource
    ShopMapper shopMapper;

    // 查询所有营业中的店铺（用户端只显示营业中的店铺）
    @GetMapping("/list")
    public Result list() {
        try {
            return Result.success(shopMapper.listOpenShops());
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

    // 修改店铺状态（营业/歇业）— 给用户端用（如果有需要）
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