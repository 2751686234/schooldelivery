package org.example.entity;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class Order {
    private Long id;             // 订单ID
    private String orderNo;      // 订单编号
    private Long userId;         // 用户ID
    private Long shopId;         // 店铺ID
    private BigDecimal totalPrice; // 总价
    private String address;      // 收货地址
    private Integer status;      // 状态（1-待取餐 2-已取餐 3-已取消）
    private Double userLng;      // 用户经度
    private Double userLat;      // 用户纬度
}