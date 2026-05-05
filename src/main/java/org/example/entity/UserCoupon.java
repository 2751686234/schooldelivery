package org.example.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserCoupon {
    private Long id;
    private Long userId;
    private Long couponId;
    private Long shopId;
    private String name;
    private String type;
    private BigDecimal value;
    private Integer status; // 0-未使用 1-已使用
    private LocalDateTime createTime;
    private LocalDateTime useTime;
}