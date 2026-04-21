package org.example.controller;
import org.example.entity.Order;
import org.example.entity.Shop;
import org.example.mapper.CartMapper;
import org.example.mapper.OrderMapper;
import org.example.service.UserShopBindService;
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

    // 🔥 注入我们的商家-店铺绑定服务
    @Resource
    private UserShopBindService userShopBindService;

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

    // ==============================
    // 🔥 【只改这里】查询店铺订单
    // ==============================
    @GetMapping("/shop/list")
    public Result shopList(Long userId) {
        try {
            if (userId == null) {
                return Result.error("用户ID不能为空");
            }

            // 🔥 通过 userId 获取商家的店铺ID
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("商家未绑定店铺");
            }

            // 继续使用你原来的逻辑查询订单
            return Result.success(orderMapper.listByShopId(shop.getId()));
        } catch (Exception e) {
            return Result.error("查询店铺订单失败：" + e.getMessage());
        }
    }

    // 取餐
    @GetMapping("/take")
    public Result take(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 2); // ✅ 改为 2（已接单/待取餐）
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
            orderMapper.updateStatus(id, 5);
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
    // 骑手取餐（状态改为3-配送中）
    @GetMapping("/rider/take")
    public Result riderTake(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 3); //  配送中
            return Result.success();
        } catch (Exception e) {
            return Result.error("骑手取餐失败：" + e.getMessage());
        }
    }

    // 骑手确认送达（状态改为4-已完成）
    @GetMapping("/complete")
    public Result complete(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 4);
            return Result.success();
        } catch (Exception e) {
            return Result.error("确认送达失败：" + e.getMessage());
        }
    }

    // 商家取消订单（状态改为5-已取消）
    @GetMapping("/shop/cancel")
    public Result shopCancel(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 5);
            return Result.success();
        } catch (Exception e) {
            return Result.error("商家取消订单失败：" + e.getMessage());
        }
    }
}