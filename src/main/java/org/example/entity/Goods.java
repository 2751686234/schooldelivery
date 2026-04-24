package org.example.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import lombok.Data; // 使用Lombok的@Data注解自动生成getter、setter等方法
/**
 * 商品实体类
 * 用于存储商品相关的信息
 */
@Data
public class Goods {
    /**
     * 商品ID
     * 使用@TableId注解标识为主键，并设置自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 店铺ID
     * 用于关联商品所属的店铺
     */
    private Long shopId;
    /**
     * 商品名称
     * 用于存储商品的名称信息
     */
    private String name;
    /**
     * 商品价格
     * 用于存储商品的价格，使用Double类型以支持小数
     */
    private Double price;
    /**
     * 商品图片
     * 用于存储商品图片的路径或URL
     */
    private String img;
    /**
     * 商品状态
     * 用于标识商品的状态，如上架、下架等
     */
    private Integer status;
}