package org.example.controller;

import org.example.entity.Cart;
import org.example.entity.Goods;
import org.example.mapper.CartMapper;
import org.example.mapper.GoodsMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 购物车控制器
 * 提供购物车的增删查功能
 */
@RestController
@RequestMapping("/cart")
public class CartController {
    @Resource
    CartMapper cartMapper;

    @Resource
    GoodsMapper goodsMapper;

    // 添加购物车（支持正数增加 / 负数减少）
    @PostMapping("/add")
    public Result add(@RequestBody Cart cart) {
        try {
            if (cart.getUserId() == null || cart.getGoodsId() == null || cart.getNum() == null || cart.getNum() == 0) {
                return Result.error("参数错误：用户ID、商品ID、数量不能为空且数量不能为0");
            }

            boolean isIncrease = cart.getNum() > 0;

            if (isIncrease) {
                // 增加数量：清空其他店铺商品
                cartMapper.clearOtherShop(cart.getUserId(), cart.getShopId());
                Cart exist = cartMapper.getByUserAndGoods(cart.getUserId(), cart.getGoodsId());
                if (exist != null) {
                    cartMapper.addNum(exist.getId(), cart.getNum());
                } else {
                    cartMapper.insert(cart);
                }
            } else {
                // 减少数量：查购物车项
                Cart exist = cartMapper.getByUserAndGoods(cart.getUserId(), cart.getGoodsId());
                if (exist != null) {
                    int newNum = exist.getNum() + cart.getNum(); // cart.getNum() 是负数
                    if (newNum <= 0) {
                        // 数量≤0 则删除
                        cartMapper.deleteById(exist.getId());
                    } else {
                        // 更新数量为 newNum（先删除再插入，或直接用addNum）
                        // 用 addNum 叠加负数
                        cartMapper.addNum(exist.getId(), cart.getNum());
                    }
                }
            }

            return Result.success();
        } catch (Exception e) {
            return Result.error("操作购物车失败：" + e.getMessage());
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
                Goods goods = goodsMapper.selectById(cart.getGoodsId());
                if (goods != null) {
                    cart.setFoodName(goods.getName());
                    cart.setPrice(goods.getPrice());
                }
            }
            return Result.success(cartList);
        } catch (Exception e) {
            return Result.error("查询购物车失败：" + e.getMessage());
        }
    }

    // 清空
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

    // 删除单条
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