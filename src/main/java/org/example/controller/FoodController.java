package org.example.controller;
import org.example.entity.Food;
import org.example.mapper.FoodMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
 * 菜品控制器
 * 提供菜品的增删改查等RESTful API接口
 */
@RestController
@RequestMapping("/food")
public class FoodController {
    @Resource
    FoodMapper foodMapper; // 菜品数据访问层对象

    // 查询店铺菜品
    @GetMapping("/list")
    public Result list(Long shopId) {
        try {
            if (shopId == null) {
                return Result.error("店铺ID不能为空");
            }
            return Result.success(foodMapper.listByShopId(shopId));
        } catch (Exception e) {
            return Result.error("查询菜品列表失败：" + e.getMessage());
        }
    }

    // 添加菜品
    @PostMapping("/add")
    public Result add(@RequestBody Food food) {
        try {
            if (food.getShopId() == null || food.getName() == null || food.getPrice() == null) {
                return Result.error("参数错误：店铺ID、菜品名称、价格不能为空");
            }
            foodMapper.insert(food);
            return Result.success();
        } catch (Exception e) {
            return Result.error("添加菜品失败：" + e.getMessage());
        }
    }

    // 修改菜品
    @PostMapping("/update")
    public Result update(@RequestBody Food food) {
        try {
            if (food.getId() == null) {
                return Result.error("菜品ID不能为空");
            }
            foodMapper.update(food);
            return Result.success();
        } catch (Exception e) {
            return Result.error("修改菜品失败：" + e.getMessage());
        }
    }

    // 删除菜品
    @GetMapping("/delete")
    public Result delete(Long id) {
        try {
            if (id == null) {
                return Result.error("菜品ID不能为空");
            }
            foodMapper.delete(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error("删除菜品失败：" + e.getMessage());
        }
    }
}