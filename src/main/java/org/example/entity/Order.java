package org.example.entity;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;             // 订单ID
    private String orderNo;      // 订单编号
    private Long userId;         // 用户ID
    private Long shopId;         // 店铺ID
    private BigDecimal totalPrice; // 总价
    private String address;      // 收货地址
    private Integer status;      // 状态（1-待接单 2-已接单 3-配送中 4-已完成 5-已取消）
    private Double userLng;      // 用户经度
    private Double userLat;      // 用户纬度
    private String shopName;     // 商家名称
    private String username;     // 客户账号
    private String name;         // 客户姓名
    private String phone;        // 客户电话
    private LocalDateTime createTime; // 下单时间
    private Long riderId;        // 外卖员id
    private Long couponId;           // 使用的优惠券ID
    private Long discountId;         // 使用的满减活动ID
    private BigDecimal discountAmount; // 优惠金额
    private String paymentMethod;    // 支付方式
    private BigDecimal finalPrice;   // 实付金额（总价-优惠）
}