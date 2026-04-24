package org.example.entity;
import lombok.Data;

/**
 * 购物车实体类
 * 使用@Data注解来自动生成getter、setter、toString等方法
 */
@Data
public class Cart {
    private Long id;           // 购物车ID
    private Long userId;       // 用户ID
    private Long goodsId;      // 商品ID
    private Long shopId;
    private Integer num;
    private String foodName;
    private Double price;

    public Long getFoodId() {
        return goodsId;
    }
}