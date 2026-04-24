package org.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 商店实体类
 * 使用@Data注解自动生成getter、setter等方法
 * 使用@TableName注解指定对应的数据库表名为"shop"
 */
@Data
@TableName("shop")
public class Shop {
    private Long id;              // 商店ID
    private String name;          // 商店名称
    private String logo;          // 商店logo
    private Double lng;           // 商店经度
    private Double lat;           // 商店纬度
    private Integer status;       // 商店状态
    private Long userId;          // 用户ID
    private String merchantUsername;  // 商家用户名
    private String merchantName;      // 商家姓名
    private String merchantPhone;     // 商家电话
}