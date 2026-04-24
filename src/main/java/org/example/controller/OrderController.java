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
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    OrderMapper orderMapper;
    @Resource
    CartMapper cartMapper;

    @Resource
    private UserShopBindService userShopBindService;

    // 创建订单
    @PostMapping("/create")
    public Result create(@RequestBody Order order) {
        try {
            if (order.getUserId() == null || order.getShopId() == null ||
                    order.getTotalPrice() == null || order.getAddress() == null) {
                return Result.error("参数错误：用户ID、店铺ID、总价、收货地址不能为空");
            }
            order.setOrderNo(UUID.randomUUID().toString().replace("-",""));
            order.setStatus(1);
            orderMapper.insert(order);
            cartMapper.clearByUserId(order.getUserId());
            return Result.success(order.getOrderNo());
        } catch (Exception e) {
            return Result.error("创建订单失败：" + e.getMessage());
        }
    }

    // 查询用户订单（自动过滤用户已删除的）
    @GetMapping("/user/list")
    public Result userList(Long userId) {
        try {
            if (userId == null) {
                return Result.error("用户ID不能为空");
            }
            return Result.success(orderMapper.listByUserIdAndNotDeleted(userId));
        } catch (Exception e) {
            return Result.error("查询用户订单失败：" + e.getMessage());
        }
    }

    // 用户删除自己的订单（仅隐藏）
    @PostMapping("/user/delete")
    public Result userDelete(@RequestBody Map<String, Object> map) {
        try {
            Long orderId = Long.valueOf(map.get("orderId").toString());
            orderMapper.userDelete(orderId);
            return Result.success();
        } catch (Exception e) {
            return Result.error("删除失败");
        }
    }

    // 查询商家订单（不受用户删除影响，仍然能看到全部）
    @GetMapping("/shop/list")
    public Result shopList(Long userId) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) {
            return Result.error("商家未绑定店铺");
        }
        return Result.success(orderMapper.listByShopId(shop.getId()));
    }

    // 取餐
    @GetMapping("/take")
    public Result take(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 2);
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

/**
 * 查询待取餐订单接口
 * 该接口用于获取所有状态为待取餐的订单信息
 *
 * @return 返回操作结果，包含待取餐订单列表或错误信息
 */
    // 查询待取餐订单
    @GetMapping("/waitTake")
    public Result waitTake() {
        try {
        // 调用orderMapper的listWaitTake方法获取待取餐订单列表
        // 并将结果封装到Result.success中返回
            return Result.success(orderMapper.listWaitTake());
        } catch (Exception e) {
        // 捕获异常并返回错误信息
            return Result.error("查询待取餐订单失败：" + e.getMessage());
        }
    }

    // 骑手取餐
    @GetMapping("/rider/take")
    public Result riderTake(Long id) {
        try {
            if (id == null) {
                return Result.error("订单ID不能为空");
            }
            orderMapper.updateStatus(id, 3);
            return Result.success();
        } catch (Exception e) {
            return Result.error("骑手取餐失败：" + e.getMessage());
        }
    }

    // 送达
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

    // 商家取消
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