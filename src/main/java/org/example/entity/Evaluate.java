package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
/**
 * 评价实体类
 * 用于存储订单评价相关信息
 */
@Data  // Lombok注解，自动生成getter、setter、toString等方法
public class Evaluate {
    private Long id;          // 评价ID
    private Long orderId;     // 订单ID
    private Long userId;      // 用户ID
    private Long shopId;      // 商店ID
    private Integer score;    // 评分
    private String content;   // 评价内容
    private LocalDateTime createTime;  // 创建时间
}