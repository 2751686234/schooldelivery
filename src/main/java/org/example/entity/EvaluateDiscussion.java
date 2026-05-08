package org.example.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EvaluateDiscussion {
    private Long id;
    private Long evaluateId;
    private Long userId;
    private Long shopId;
    private String content;
    private LocalDateTime createTime;

    // 非数据库字段
    private String username;
}