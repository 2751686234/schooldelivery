package org.example.entity;
import lombok.Data;
@Data
public class Cart {
    private Long id;         // 购物车ID
    private Long userId;     // 用户ID
    private Long foodId;     // 菜品ID
    private Long shopId;     // 店铺ID
    private Integer num;     // 菜品数量
    private String foodName; // 菜品名称
    private Double price;    // 菜品单价
}