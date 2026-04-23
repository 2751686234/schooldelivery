package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("shop")
public class Shop {
    private Long id;
    private String name;
    private String logo;
    private Double lng;
    private Double lat;
    private Integer status;
    private Long userId;
    private String merchantUsername;
    private String merchantName;
    private String merchantPhone;
}