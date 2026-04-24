package org.example.mapper;

import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

/**
 * 系统日志数据访问接口
 * 提供对系统日志数据的查询操作
 */
public interface SysLogMapper {
    /**
     * 查询系统日志列表
     * 按照创建时间降序排列返回所有日志记录
     * @return 返回包含日志信息的Map列表，每个Map代表一条日志记录
     */
    @Select("SELECT * FROM sys_log ORDER BY create_time DESC")
    List<Map<String, Object>> list();
}