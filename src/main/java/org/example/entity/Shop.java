package org.example.entity;
import lombok.Data;
@Data
public class Shop {
    private Long id;         // 店铺ID
    private String name;     // 店铺名称
    private String logo;     // 店铺LOGO
    private Double lng;      // 店铺经度
    private Double lat;      // 店铺纬度
    private Integer status;  // 状态（1-营业 2-歇业）
}