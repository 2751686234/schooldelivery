package org.example.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 用于存储用户相关信息，包括基本信息、订单数据等
 */
@Data
public class User {
    private Long id;                    // 用户ID
    private String username;            // 用户名
    private String password;            // 密码
    private String name;                // 真实姓名
    private String phone;               // 手机号
    private String address;             // 地址
    private Integer role;               // 用户角色 1用户 2商家 3外送员 4管理员
    private LocalDateTime createTime;   // 创建时间
    private Integer orderCount;  // 下单次数
    private Double totalSpend;   // 累计消费金额
    private Integer status; // 0禁用 1正常
}