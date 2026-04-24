package org.example.entity;
import lombok.Data;
import java.time.LocalDateTime;
import lombok.Data;
import java.time.LocalDateTime;
/**
 * 日志实体类
 * 用于存储系统操作日志的相关信息
 */
@Data
public class Log {
    /**
     * 日志ID
     * 唯一标识一条日志记录
     */
    private Long id;
    /**
     * 用户名
     * 记录执行操作的用户名称
     */
    private String username;
    /**
     * 日志内容
     * 记录具体的操作信息或描述
     */
    private String content;
    /**
     * 创建时间
     * 记录日志生成的具体时间点
     */
    private LocalDateTime createTime;
}