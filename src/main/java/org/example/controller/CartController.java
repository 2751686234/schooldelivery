package org.example.controller;
import org.example.entity.Cart;
import org.example.entity.Food;
import org.example.mapper.CartMapper;
import org.example.mapper.FoodMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Resource
    CartMapper cartMapper;

    @Resource
    FoodMapper foodMapper;

    // 添加购物车
    @PostMapping("/add")
    public Result add(@RequestBody Cart cart) {
        try {
            if (cart.getUserId() == null || cart.getFoodId() == null || cart.getNum() == null || cart.getNum() <= 0) {
                return Result.error("参数错误：用户ID、菜品ID、数量不能为空且数量大于0");
            }
            cartMapper.insert(cart);
            return Result.success();
        } catch (Exception e) {
            return Result.error("添加购物车失败：" + e.getMessage());
        }
    }

    // 查询用户购物车
    @GetMapping("/list")
    public Result list(Long userId) {
        try {
            if (userId == null) {
                return Result.error("用户ID不能为空");
            }
            List<Cart> cartList = cartMapper.listByUserId(userId);
            for (Cart cart : cartList) {
                Food food = foodMapper.selectById(cart.getFoodId());
                if (food != null) {
                    cart.setFoodName(food.getName());
                    cart.setPrice(food.getPrice().doubleValue());
                }
            }

            return Result.success(cartList);
        } catch (Exception e) {
            return Result.error("查询购物车失败：" + e.getMessage());
        }
    }

    // 清空用户购物车
    @DeleteMapping("/clear")
    public Result clear(Long userId) {
        try {
            if (userId == null) {
                return Result.error("用户ID不能为空");
            }
            cartMapper.clearByUserId(userId);
            return Result.success();
        } catch (Exception e) {
            return Result.error("清空购物车失败：" + e.getMessage());
        }
    }

    // 删除购物车单条记录
    @DeleteMapping("/delete")
    public Result delete(Long id) {
        try {
            if (id == null) {
                return Result.error("购物车记录ID不能为空");
            }
            cartMapper.deleteById(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error("删除购物车记录失败：" + e.getMessage());
        }
    }
}