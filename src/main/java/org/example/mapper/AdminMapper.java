package org.example.mapper;

import org.apache.ibatis.annotations.Select;

public interface AdminMapper {

    @Select("SELECT COUNT(*) FROM user")
    int getUserCount();

    @Select("SELECT COUNT(*) FROM shop")
    int getShopCount();

    @Select("SELECT COUNT(*) FROM goods")
    int getGoodsCount();

    @Select("SELECT COUNT(*) FROM `order` WHERE DATE(create_time) = CURDATE()")
    int getTodayOrderCount();
}