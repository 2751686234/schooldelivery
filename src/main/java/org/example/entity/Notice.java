package org.example.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Notice {
    private Long id;
    private String title;
    private String image;
    private String content;
    private Integer type;
    private Integer status;
    private LocalDateTime createTime;
}