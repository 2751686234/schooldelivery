package org.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户店铺绑定实体类
 * 用于表示用户与店铺之间的绑定关系
 */
@Data
@TableName("user_shop_bind")
public class UserShopBind {
    /**
     * 主键ID
     * 使用数据库自增方式生成
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户ID
     * 关联系统中的用户表
     */
    private Long userId;
    /**
     * 店铺ID
     * 关联系统中的店铺表
     */
    private Long shopId;
    /**
     * 是否为默认店铺标识
     * 1表示默认店铺，0表示非默认店铺
     */
    private Integer isDefault;
}