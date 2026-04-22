package org.example.mapper;

import org.example.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
import java.util.Map;

public interface UserMapper {
    @Select("select * from user where username=#{username}")
    User getByUsername(String username);

    @Insert("insert into user(username,password,name,phone,address,role,create_time) " +
            "values(#{username},#{password},#{name},#{phone},#{address},#{role},now())")
    int insert(User user);

    @Select("select * from user")
    List<User> list();

    @Update("update user set name=#{name}, phone=#{phone}, address=#{address} where id=#{id}")
    void updateById(User user);

    // ====================== 【客户管理】 ======================
    @Select("SELECT u.*, " +
            "IFNULL(us.order_count,0) AS orderCount, " +
            "IFNULL(us.total_spend,0) AS totalSpend " +
            "FROM user u " +
            "LEFT JOIN user_stats us ON u.id = us.user_id")
    List<User> selectShopCustomerList(Long shopId);

    // ====================== 【财务概览】 ======================
    @Select("SELECT " +
            "IFNULL(SUM(CASE WHEN DATE(o.create_time)=CURDATE() THEN o.total_price ELSE 0 END),0) AS todayIncome, " +
            "IFNULL(SUM(CASE WHEN MONTH(o.create_time)=MONTH(NOW()) THEN o.total_price ELSE 0 END),0) AS monthIncome, " +
            "IFNULL(COUNT(CASE WHEN DATE(o.create_time)=CURDATE() THEN o.id ELSE NULL END),0) AS todayOrder, " +
            "IFNULL(COUNT(CASE WHEN MONTH(o.create_time)=MONTH(NOW()) THEN o.id ELSE NULL END),0) AS monthOrder " +
            "FROM `order` o WHERE o.shop_id=#{shopId} AND o.status IN (2,3,4)")
    Map<String, Object> selectFinanceOverview(Long shopId);

    // ====================== 【数据概览】 ======================
    @Select("SELECT " +
            "IFNULL(COUNT(o.id),0) AS totalOrder, " +
            "IFNULL(SUM(o.total_price),0) AS totalSales, " +
            "IFNULL(COUNT(DISTINCT o.user_id),0) AS totalUser, " +
            "IFNULL(AVG(o.total_price),0) AS averagePrice " +
            "FROM `order` o WHERE o.shop_id=#{shopId}")
    Map<String, Object> selectDataOverview(Long shopId);
}