package org.example.mapper;

import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

public interface SysLogMapper {
    @Select("SELECT * FROM sys_log ORDER BY create_time DESC")
    List<Map<String, Object>> list();
}