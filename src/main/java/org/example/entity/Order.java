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
    private BigDecimal totalPrice; // 总价：唯一标识一个订单
    private String address;      // 收货地址：订单的唯一编号，用于标识和查询
    private Integer status;      // 状态（1-待取餐 2-已取餐 3-已取消）：下单用户的唯一标识
    private Double userLng;      // 用户经度：所属商家的唯一标识
    private Double userLat;      // 用户纬度：订单的总金额，使用BigDecimal确保精度
    private String shopName;    // 商家名称（用户订单页用）：订单的配送地址
    private String username;    // 客户账号（商家订单页用）：订单当前的状态
    private String name;        // 客户姓名（商家订单页用）：用户位置的经度坐标
    private String phone;       // 客户电话（商家订单页用）：用户位置的纬度坐标
    private LocalDateTime createTime; // 下单时间：用于用户端显示
    private Long riderId; // 外卖员id：商家端显示的客户账号
}：商家端显示的客户姓名