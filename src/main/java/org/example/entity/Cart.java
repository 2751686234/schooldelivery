package org.example.entity;
import lombok.Data;

@Data
public class Cart {
    private Long id;
    private Long userId;
    private Long goodsId;   // 改成 goodsId
    private Long shopId;
    private Integer num;
    private String foodName;
    private Double price;

    public Long getFoodId() {
        return goodsId;
    }
}