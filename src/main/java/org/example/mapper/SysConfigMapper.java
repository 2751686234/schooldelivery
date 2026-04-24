package org.example.mapper;

import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.Map;

/**
 * 系统配置数据访问接口
 * 用于系统配置信息的查询和更新操作
 */
public interface SysConfigMapper {

    /**
     * 查询系统配置信息
     * @return 返回包含系统配置信息的Map集合
     */
    @Select("SELECT * FROM sys_config WHERE id=1")
    Map<String, Object> getConfig();

    /**
     * 更新系统配置信息
     * @param map 包含需要更新的配置信息的Map集合，包含平台名称、logo、服务电话和平台费率等字段
     */
    @Update("UPDATE sys_config SET " +
            "platform_name=#{name}, " +
            "logo=#{logo}, " +
            "service_phone=#{servicePhone}, " +
            "platform_rate=#{rate} " +
            "WHERE id=1")
    void updateConfig(Map<String, Object> map);
}