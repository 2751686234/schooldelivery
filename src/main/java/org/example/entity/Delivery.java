package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
/**
 * 配送实体类
 * 用于存储配送相关的信息
 */
@Data  // 使用Lombok的@Data注解，自动生成getter、setter、toString等方法
public class Delivery {
    private Long id;                // 配送ID，唯一标识一次配送
    private Long orderId;           // 关联的订单ID，标识属于哪个订单
    private Long deliveryUserId;    // 配送人员ID，标识负责配送的人员
    private Double lng;             // 经度坐标，用于定位配送位置
    private Double lat;             // 纬度坐标，用于定位配送位置
    private Integer status;         // 配送状态，如：0-未配送，1-配送中等
    private LocalDateTime updateTime; // 更新时间，记录配送信息最后修改的时间
}