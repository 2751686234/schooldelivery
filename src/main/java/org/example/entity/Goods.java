package org.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("goods")
public class Goods {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long shopId;    // 🔥 商店ID（绑定用）
    private String name;
    private Double price;
    private Integer stock;
    private Integer status; // 1上架 0下架
    private String img;
}