package org.example.controller;

import org.example.entity.*;
import org.example.mapper.CartMapper;
import org.example.mapper.GoodsMapper;
import org.example.mapper.OrderMapper;
import org.example.mapper.UserCouponMapper;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    OrderMapper orderMapper;

    @Resource
    CartMapper cartMapper;

    @Resource
    GoodsMapper goodsMapper;

    @Resource
    private UserShopBindService userShopBindService;

    @Resource
    private UserCouponMapper userCouponMapper;

    @Resource
    private DataSource dataSource;

    // 创建订单（接收前端算好的优惠金额，直接保存）
    @PostMapping("/create")
    public Result create(@RequestBody Order order) {
        try {
            if (order.getUserId() == null || order.getShopId() == null ||
                    order.getTotalPrice() == null || order.getAddress() == null) {
                return Result.error("参数错误：用户ID、店铺ID、总价、收货地址不能为空");
            }

            // 1. 自动赋值下单人手机号
            String userPhone = orderMapper.getUserPhoneByUserId(order.getUserId());
            order.setPhone(userPhone);

            // 2. 使用前端传过来的优惠金额和实付金额（前端已算好）
            if (order.getDiscountAmount() == null) {
                order.setDiscountAmount(BigDecimal.ZERO);
            }
            if (order.getFinalPrice() == null) {
                order.setFinalPrice(order.getTotalPrice());
            }

            // 3. 如果使用了优惠券，标记为已使用
            if (order.getCouponId() != null) {
                UserCoupon uc = userCouponMapper.getById(order.getCouponId());
                if (uc != null && uc.getStatus() == 0) {
                    userCouponMapper.useCoupon(order.getCouponId());
                }
            }

            // 4. 构建订单
            order.setOrderNo(UUID.randomUUID().toString().replace("-", ""));
            order.setStatus(1);
            orderMapper.insert(order);

            // 5. 写入商品明细
            List<Cart> cartList = cartMapper.listByUserId(order.getUserId());
            // AI辅助生成：豆包-R1-0528, 2026-04-17
            // 功能：从 goods 表获取真实商品名称，修复购物车清空失败
            for (Cart cart : cartList) {
                Goods goods = goodsMapper.selectById(cart.getGoodsId());
                String goodsName = (goods != null) ? goods.getName() : "";
                orderMapper.insertOrderGoods(
                        order.getId(),
                        cart.getGoodsId(),
                        goodsName,  // 修复：使用goods表真实名称
                        cart.getNum(),
                        cart.getPrice()
                );
            }

            // 6. 清空购物车
            cartMapper.clearByUserId(order.getUserId());
            Map<String, Object> result = new HashMap<>();
            result.put("orderNo", order.getOrderNo());
            result.put("discountAmount", order.getDiscountAmount());
            result.put("finalPrice", order.getFinalPrice());
            return Result.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("创建订单失败：" + e.getMessage());
        }
    }

    /**
     * 根据订单ID 查询该订单的商品明细
     */
    @GetMapping("/goods/detail")
    public Result getOrderGoodsDetail(@RequestParam Long orderId){
        return Result.success(orderMapper.getOrderGoodsByOrderId(orderId));
    }

    /**
     * 查询订单商家+骑手信息
     */
    @GetMapping("/extra/info")
    public Result getOrderExtraInfo(@RequestParam Long orderId) {
        return Result.success(orderMapper.getOrderExtraInfo(orderId));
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
    public Result userDelete(@RequestBody java.util.Map<String, Object> map) {
        try {
            Long orderId = Long.valueOf(map.get("orderId").toString());
            orderMapper.userDelete(orderId);
            return Result.success();
        } catch (Exception e) {
            return Result.error("删除失败");
        }
    }

    // 查询商家订单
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

    // 查询待取餐订单
    @GetMapping("/waitTake")
    public Result waitTake() {
        try {
            return Result.success(orderMapper.listWaitTake());
        } catch (Exception e) {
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