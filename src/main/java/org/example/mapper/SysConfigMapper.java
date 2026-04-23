package org.example.mapper;

import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.Map;

public interface SysConfigMapper {

    @Select("SELECT * FROM sys_config WHERE id=1")
    Map<String, Object> getConfig();

    @Update("UPDATE sys_config SET " +
            "platform_name=#{name}, " +
            "logo=#{logo}, " +
            "service_phone=#{servicePhone}, " +
            "platform_rate=#{rate} " +
            "WHERE id=1")
    void updateConfig(Map<String, Object> map);
}