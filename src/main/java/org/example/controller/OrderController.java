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

    // 创建订单（支持优惠券和满减）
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
            // 2. 计算优惠金额
            BigDecimal totalPrice = order.getTotalPrice();
            BigDecimal finalDiscount = BigDecimal.ZERO;
            // 2.1 处理优惠券
            if (order.getCouponId() != null) {
                UserCoupon uc = userCouponMapper.getById(order.getCouponId());
                if (uc != null && uc.getStatus() == 0) {
                    BigDecimal couponDiscount = BigDecimal.ZERO;
                    if ("无门槛券".equals(uc.getType())) {
                        couponDiscount = uc.getValue();
                    } else if ("满减券".equals(uc.getType())) {
                        // 查询满减门槛
                        try (Connection conn = dataSource.getConnection()) {
                            PreparedStatement ps = conn.prepareStatement(
                                    "SELECT min_amount FROM coupon WHERE id=?");
                            ps.setLong(1, order.getCouponId());
                            ResultSet rs = ps.executeQuery();
                            if (rs.next()) {
                                BigDecimal minAmount = rs.getBigDecimal("min_amount");
                                if (totalPrice.compareTo(minAmount) >= 0) {
                                    couponDiscount = uc.getValue();
                                }
                            }
                        }
                    } else if ("折扣券".equals(uc.getType())) {
                        BigDecimal rate = uc.getValue().divide(new BigDecimal("10"), 2, BigDecimal.ROUND_HALF_UP);
                        couponDiscount = totalPrice.multiply(BigDecimal.ONE.subtract(rate));
                    }
                    if (couponDiscount.compareTo(totalPrice) > 0) {
                        couponDiscount = totalPrice;
                    }
                    finalDiscount = finalDiscount.add(couponDiscount);
                    // 标记优惠券已使用
                    userCouponMapper.useCoupon(order.getCouponId());
                    System.out.println("✅ 优惠券已使用，优惠金额：" + couponDiscount);
                }
            }
            // 2.2 处理满减活动
            if (order.getDiscountId() != null) {
                try (Connection conn = dataSource.getConnection()) {
                    PreparedStatement ps = conn.prepareStatement(
                            "SELECT * FROM discount WHERE id=? AND status=1");
                    ps.setLong(1, order.getDiscountId());
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        BigDecimal conditionPrice = rs.getBigDecimal("condition_price");
                        BigDecimal discountValue = rs.getBigDecimal("discount");
                        System.out.println("🔍 满减活动检查：");
                        System.out.println("  - 条件金额：" + conditionPrice);
                        System.out.println("  - 减免金额：" + discountValue);
                        System.out.println("  - 商品总价：" + totalPrice);
                        System.out.println("  - 是否满足条件：" + (totalPrice.compareTo(conditionPrice) >= 0));
                        if (totalPrice.compareTo(conditionPrice) >= 0) {
                            // 检查满减后的金额不能小于0
                            if (discountValue.compareTo(totalPrice.subtract(finalDiscount)) > 0) {
                                discountValue = totalPrice.subtract(finalDiscount);
                            }
                            finalDiscount = finalDiscount.add(discountValue);
                            System.out.println("✅ 满减已应用，减免：" + discountValue);
                        } else {
                            System.out.println("❌ 不满足满减条件，未应用");
                        }
                    } else {
                        System.out.println("❌ 未找到生效的满减活动（discountId=" + order.getDiscountId() + "）");
                    }
                }
            }
            // 优惠总金额不能超过总价
            if (finalDiscount.compareTo(totalPrice) > 0) {
                finalDiscount = totalPrice;
            }
            BigDecimal finalPrice = totalPrice.subtract(finalDiscount);
            System.out.println("💰 订单结算：总价=" + totalPrice + ", 总优惠=" + finalDiscount + ", 实付=" + finalPrice);
            // 3. 构建订单
            order.setOrderNo(UUID.randomUUID().toString().replace("-", ""));
            order.setStatus(1);
            order.setDiscountAmount(finalDiscount);
            order.setFinalPrice(finalPrice);
            orderMapper.insert(order);
            // 4. 写入商品明细
            List<Cart> cartList = cartMapper.listByUserId(order.getUserId());
            for (Cart cart : cartList) {
                Goods goods = goodsMapper.selectById(cart.getGoodsId());
                String goodsName = (goods != null) ? goods.getName() : "";
                Double goodsPrice = (goods != null) ? goods.getPrice() : 0.0;
                orderMapper.insertOrderGoods(
                        order.getId(), cart.getGoodsId(), goodsName,
                        cart.getNum(), goodsPrice
                );
            }
            // 5. 清空购物车
            cartMapper.clearByUserId(order.getUserId());
            Map<String, Object> result = new HashMap<>();
            result.put("orderNo", order.getOrderNo());
            result.put("discountAmount", finalDiscount);
            result.put("finalPrice", finalPrice);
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