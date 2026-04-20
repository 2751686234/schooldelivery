package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Evaluate {
    private Long id;
    private Long orderId;
    private Long userId;
    private Long shopId;
    private Integer score;
    private String content;
    private LocalDateTime createTime;
}