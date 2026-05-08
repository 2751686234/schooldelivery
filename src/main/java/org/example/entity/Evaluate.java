package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Evaluate {
    private Long id;          // 评价ID
    private Long orderId;     // 订单ID
    private Long userId;      // 用户ID
    private Long shopId;      // 商店ID
    private Integer score;    // 评分
    private String content;   // 评价内容
    private Integer type;     // 1-首次评价 2-追评
    private LocalDateTime createTime;  // 创建时间
    // 非数据库字段（关联查询用）
    private String username;  // 用户名称
}