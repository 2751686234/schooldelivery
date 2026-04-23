package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.entity.User;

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

    // ====================== 【根据ID查询用户】 ======================
    @Select("select * from user where id=#{id}")
    User getById(@Param("id") Long id);

    // ====================== 【修改密码】 ======================
    @Update("update user set password=#{newPwd} where id=#{id}")
    void updatePwd(@Param("id") Long id, @Param("newPwd") String newPwd);

    // ====================== 【客户管理 - 支持搜索】 ======================
    @Select("SELECT u.*, " +
            "COUNT(o.id) AS orderCount, " +
            "IFNULL(SUM(o.total_price), 0) AS totalSpend " +
            "FROM `user` u " +
            "JOIN `order` o ON u.id = o.user_id " +
            "WHERE o.shop_id = #{shopId} " +
            "AND (u.name LIKE CONCAT('%', #{keyword}, '%') OR u.phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "GROUP BY u.id")
    List<User> selectShopCustomerList(
            @Param("shopId") Long shopId,
            @Param("keyword") String keyword
    );

    // ====================== 【财务概览】 ======================
    @Select("SELECT " +
            "IFNULL(SUM(CASE WHEN DATE(o.create_time)=CURDATE() THEN o.total_price ELSE 0 END),0) AS todayIncome, " +
            "IFNULL(SUM(CASE WHEN MONTH(o.create_time)=MONTH(NOW()) THEN o.total_price ELSE 0 END),0) AS monthIncome, " +
            "IFNULL(COUNT(CASE WHEN DATE(o.create_time)=CURDATE() THEN o.id ELSE NULL END),0) AS todayOrder, " +
            "IFNULL(COUNT(CASE WHEN MONTH(o.create_time)=MONTH(NOW()) THEN o.id ELSE NULL END),0) AS monthOrder " +
            "FROM `order` o WHERE o.shop_id=#{shopId} AND o.status IN (2,3,4)")
    Map<String, Object> selectFinanceOverview(Long shopId);

    // ====================== 【数据概览 - 含复购率】 ======================
    @Select("SELECT " +
            "IFNULL(COUNT(o.id), 0) AS totalOrder, " +
            "IFNULL(SUM(o.total_price), 0) AS totalSales, " +
            "IFNULL(COUNT(DISTINCT o.user_id), 0) AS totalUser, " +
            "IFNULL(AVG(o.total_price), 0) AS averagePrice, " +
            "IFNULL( " +
            "   (SELECT COUNT(*) FROM ( " +
            "       SELECT user_id FROM `order` " +
            "       WHERE shop_id=#{shopId} AND status=4 " +
            "       GROUP BY user_id HAVING COUNT(*) >= 2 " +
            "   ) AS temp) / COUNT(DISTINCT o.user_id) * 100 " +
            ", 0) AS repeatRate " +
            "FROM `order` o " +
            "WHERE o.shop_id=#{shopId} AND o.status=4")
    Map<String, Object> selectDataOverview(Long shopId);

    // ====================== 【近7日销量趋势】 ======================
    @Select("SELECT DATE(create_time) AS date, " +
            "COUNT(*) AS orderCount, " +
            "IFNULL(SUM(total_price), 0) AS sales " +
            "FROM `order` " +
            "WHERE shop_id=#{shopId} " +
            "AND create_time >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) " +
            "AND status=4 " +
            "GROUP BY DATE(create_time) " +
            "ORDER BY date ASC")
    List<Map<String, Object>> select7DayTrend(Long shopId);

    // ====================== 【商品销量排行】 ======================
    @Select("SELECT " +
            "g.name, " +
            "COUNT(o.id) AS sales, " +
            "IFNULL(SUM(o.total_price), 0) AS income, " +
            "ROUND(COUNT(o.id)*100/(SELECT COUNT(*) FROM `order` WHERE shop_id=#{shopId} AND status=4), 1) AS ratio " +
            "FROM `order` o " +
            "LEFT JOIN goods g ON o.shop_id = g.shop_id " +
            "WHERE o.shop_id=#{shopId} " +
            "AND o.status=4 " +
            "GROUP BY g.id, g.name " +
            "ORDER BY sales DESC " +
            "LIMIT 10")
    List<Map<String, Object>> selectGoodsSalesRank(Long shopId);
    // ====================== 【管理员 - 删除用户】 ======================
    @Delete("delete from user where id=#{id}")
    void deleteById(@Param("id") Long id);
    // 只更新用户状态，不会影响其他字段
    @Update("UPDATE `user` SET status=#{status} WHERE id=#{id}")
    void updateUserStatus(@Param("id") Long id, @Param("status") Integer status);
    // 管理员统计：总用户数
    @Select("SELECT COUNT(*) FROM user")
    int countAll();
    // 管理员统计：总商家数（role=2）
    @Select("SELECT COUNT(*) FROM user WHERE role=2")
    int countShop();
}