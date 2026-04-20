package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Delivery {
    private Long id;
    private Long orderId;
    private Long deliveryUserId;
    private Double lng;
    private Double lat;
    private Integer status;
    private LocalDateTime updateTime;
}