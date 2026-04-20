package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Log {
    private Long id;
    private String username;
    private String content;
    private LocalDateTime createTime;
}