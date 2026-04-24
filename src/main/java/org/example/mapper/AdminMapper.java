package org.example.mapper;

import org.apache.ibatis.annotations.Select;

/**
 * AdminMapper接口 - 定义管理员相关的数据访问方法
 * 该接口使用了MyBatis的注解来映射SQL查询
 */
public interface AdminMapper {

    /**
     * 查询用户总数
     * @return 返回数据库中用户表的总记录数
     */
    @Select("SELECT COUNT(*) FROM user")
    int getUserCount();

    /**
     * 查询商店总数
     * @return 返回数据库中商店表的总记录数
     */
    @Select("SELECT COUNT(*) FROM shop")
    int getShopCount();

    /**
     * 查询商品总数
     * @return 返回数据库中商品表的总记录数
     */
    @Select("SELECT COUNT(*) FROM goods")
    int getGoodsCount();

    /**
     * 查询今日订单总数
     * @return 返回数据库中订单表中创建日期为今天的记录数
     */
    @Select("SELECT COUNT(*) FROM `order` WHERE DATE(create_time) = CURDATE()")
    int getTodayOrderCount();
}