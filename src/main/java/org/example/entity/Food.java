package org.example.entity;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class Food {
    private Long id;         // 菜品ID
    private Long shopId;     // 店铺ID
    private String name;     // 菜品名称
    private BigDecimal price;// 菜品价格
    private Integer stock;   // 库存
    private String pic;      // 菜品图片
    private Integer status;  // 状态（1-上架 2-下架）
}