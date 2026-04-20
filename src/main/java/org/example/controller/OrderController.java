package org.example.controller;
import org.example.entity.Order;
import org.example.mapper.CartMapper;
import org.example.mapper.OrderMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.UUID;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    OrderMapper orderMapper;
    @Resource
    CartMapper cartMapper;

    // 创建订单
    @PostMapping("/create")
    public Result create(@RequestBody Order order) {
        try {
            // 参数校验
            if (order.getUserId() == null || order.getShopId() == null ||
                    order.getTotalPrice() == null || order.getAddress() == null) {
                return Result.error("参数错误：用户ID、店铺ID、总价、收货地址不能为空");
            }
            order.setOrderNo(UUID.randomUUID().toString().replace("-",""));
            order.setStatus(1); // 1-待取餐
            orderMapper.insert(order);
            cartMapper.clearByUserId(order.getUserId()); // 创建订单后清空购物车
            return Result.success(order.getOrderNo());
        } catch (Exception e) {
            return Result.error("创建订单失败：" + e.getMessage());
        }
    }

    // 查询用户订单
    @GetMapping("/user/list")
    public Result userList(Long userId) {
        try {
            if (userId == null) {
                return Result.error("用户ID不能为空");
            }
            return Result.success(orderMapper.listByUserId(userId));
        } catch (Exception e) {
            return Result.error("查询用户订单失败：" + e.getMessage());
        }
    }

    // 查询店铺订单
    @GetMapping("/shop/list")
    public Result shopList(Long shopId) {
        try {
            if (shopId == null) {
                return Result.error("店铺ID不能为空");
            }
            return Result.success(orderMapper.listByShopId(shopId));
        } catch (Exception e) {
            return Result.error("查询店铺订单失败：" + e.getMessage());
        }
    }

    // 取餐（修改订单状态为已取餐）
    @GetMapping("/take")
    public Result take(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 2); // 2-已取餐
            return Result.success();
        } catch (Exception e) {
            return Result.error("确认取餐失败：" + e.getMessage());
        }
    }

    // 取消订单
    @GetMapping("/cancel")
    public Result cancel(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 3); // 3-已取消
            return Result.success();
        } catch (Exception e) {
            return Result.error("取消订单失败：" + e.getMessage());
        }
    }

    // 查询待取餐订单
    @GetMapping("/waitTake")
    public Result waitTake() {
        try {
            return Result.success(orderMapper.listWaitTake());
        } catch (Exception e) {
            return Result.error("查询待取餐订单失败：" + e.getMessage());
        }
    }
}