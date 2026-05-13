package org.example.mapper;
import org.apache.ibatis.annotations.*;
import org.example.entity.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 订单数据访问接口，定义了订单相关的数据库操作方法
 */
public interface OrderMapper {

    /**
     * 插入一条订单记录
     * @param order 订单对象，包含订单的所有信息
     * @return 影响的行数，成功插入返回1
     */
    @Insert("insert into `order`(order_no,user_id,shop_id,total_price,address,status,user_lng,user_lat,phone," +
            "coupon_id,discount_id,discount_amount,payment_method,final_price,create_time) " +
            "values(#{orderNo},#{userId},#{shopId},#{totalPrice},#{address},#{status},#{userLng},#{userLat},#{phone}," +
            "#{couponId},#{discountId},#{discountAmount},#{paymentMethod},#{finalPrice},now())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    /**
     * 根据用户ID查询该用户的所有未删除订单
     * @param userId 用户ID
     * @return 订单列表，按创建时间降序排列
     */
    @Select("SELECT o.*, s.name AS shopName FROM `order` o LEFT JOIN shop s ON o.shop_id = s.id WHERE o.user_id=#{userId} AND o.user_deleted=0 ORDER BY o.create_time DESC")
    List<Order> listByUserIdAndNotDeleted(Long userId);

    // 商家订单列表（增加实付金额、优惠金额、支付方式）
    @Select("SELECT " +
            "o.id, o.order_no, o.total_price, o.final_price, o.discount_amount, o.payment_method, " +
            "o.address, o.status, o.create_time, " +
            "u.name AS name, " +
            "u.phone AS phone " +
            "FROM `order` o " +
            "LEFT JOIN `user` u ON o.user_id = u.id " +
            "WHERE o.shop_id=#{shopId} " +
            "ORDER BY o.create_time DESC")
    List<Order> listByShopId(Long shopId);

    @Select("select * from `order` where status=1")
    List<Order> listWaitTake();

    @Update("update `order` set status=#{status} where id=#{id}")
    int updateStatus(Long id, Integer status);

    @Update("update `order` set user_deleted=1 where id=#{orderId}")
    void userDelete(Long orderId);

    // 时间段收入统计（商家财务）- 使用实付金额
    @Select("SELECT IFNULL(SUM(IFNULL(final_price, total_price)), 0) FROM `order` " +
            "WHERE shop_id=#{shopId} " +
            "AND create_time BETWEEN #{start} AND #{end} " +
            "AND status=4")
    BigDecimal getIncomeByDate(@Param("shopId") Long shopId,
                               @Param("start") LocalDateTime start,
                               @Param("end") LocalDateTime end);

    // 时间段订单数统计
    @Select("SELECT COUNT(*) FROM `order` " +
            "WHERE shop_id=#{shopId} " +
            "AND create_time BETWEEN #{start} AND #{end} " +
            "AND status=4")
    Integer getOrderCountByDate(@Param("shopId") Long shopId,
                                @Param("start") LocalDateTime start,
                                @Param("end") LocalDateTime end);

    // 全部财务订单
    @Select("SELECT o.*, u.name AS name, u.phone AS phone " +
            "FROM `order` o " +
            "LEFT JOIN `user` u ON o.user_id = u.id " +
            "WHERE o.shop_id=#{shopId} " +
            "AND o.status=4 " +
            "ORDER BY o.create_time DESC")
    List<Order> getFinanceListAll(@Param("shopId") Long shopId);

    // 按日期范围查询
    @Select("SELECT o.*, u.name AS name, u.phone AS phone " +
            "FROM `order` o " +
            "LEFT JOIN `user` u ON o.user_id = u.id " +
            "WHERE o.shop_id=#{shopId} " +
            "AND DATE(o.create_time) BETWEEN #{startDate} AND #{endDate} " +
            "AND o.status=4 " +
            "ORDER BY o.create_time DESC")
    List<Order> getFinanceListByDate(
            @Param("shopId") Long shopId,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );


    // 外卖员专用

    // 查询所有待接单（status=1）+ 关联商家、用户名
    @Select("SELECT o.*, s.name AS shopName, u.name AS name, u.address " +
            "FROM `order` o " +
            "LEFT JOIN shop s ON o.shop_id = s.id " +
            "LEFT JOIN `user` u ON o.user_id = u.id " +
            "WHERE o.status IN (1, 2)")
    List<Order> listRiderWaitOrders();

    // 接单：更新状态为2 + 绑定外卖员ID
    @Update("UPDATE `order` SET status=2, rider_id=#{riderId} WHERE id=#{orderId}")
    int riderTakeOrder(@Param("orderId") Long orderId, @Param("riderId") Long riderId);
    // 今日接单数
    @Select("SELECT COUNT(*) FROM `order` WHERE rider_id = #{riderId} AND DATE(create_time) = CURDATE() AND status >= 2")
    int countTodayOrders(@Param("riderId") Long riderId);

    // 累计接单数
    @Select("SELECT COUNT(*) FROM `order` WHERE rider_id = #{riderId} AND status >= 2")
    int countTotalOrders(@Param("riderId") Long riderId);

    // 骑手今日收入 - 使用实付金额
    @Select("SELECT IFNULL(SUM(IFNULL(final_price, total_price)), 0) FROM `order` " +
            "WHERE rider_id = #{riderId} AND DATE(create_time) = CURDATE() AND status = 4")
    BigDecimal sumTodayIncome(@Param("riderId") Long riderId);

    // 骑手累计收入 - 使用实付金额
    @Select("SELECT IFNULL(SUM(IFNULL(final_price, total_price)), 0) FROM `order` " +
            "WHERE rider_id = #{riderId} AND status = 4")
    BigDecimal sumTotalIncome(@Param("riderId") Long riderId);
    //骑手的订单
    @Select("SELECT o.*, s.name AS shopName, u.name, u.address " +
            "FROM `order` o " +
            "LEFT JOIN shop s ON o.shop_id = s.id " +
            "LEFT JOIN `user` u ON o.user_id = u.id " +
            "WHERE o.rider_id = #{riderId} " +
            "ORDER BY o.create_time DESC")
    List<Order> listMyRiderOrders(@Param("riderId") Long riderId);
    //管理员全平台订单查询（增加实付金额相关字段）
    @Select("<script>"
            + "SELECT "
            + "o.id, "
            + "o.order_no, "
            + "o.user_id, "
            + "o.shop_id, "
            + "o.total_price, "
            + "o.final_price, "
            + "o.discount_amount, "
            + "o.payment_method, "
            + "o.address, "
            + "o.status, "
            + "o.create_time, "
            + "o.accept_time, "
            + "o.finish_time, "
            + "u.name AS username, "
            + "u.phone AS phone, "
            + "s.name AS shopName "
            + "FROM `order` o "
            + "LEFT JOIN shop s ON o.shop_id = s.id "
            + "LEFT JOIN user u ON o.user_id = u.id "
            + "<where>"
            + "   <if test='orderNo != null and orderNo != \"\"'>"
            + "       AND o.order_no LIKE CONCAT('%', #{orderNo}, '%')"
            + "   </if>"
            + "   <if test='status != null'>"
            + "       AND o.status = #{status}"
            + "   </if>"
            + "</where>"
            + "ORDER BY o.create_time DESC"
            + "</script>")
    List<Order> adminListOrders(
            @Param("orderNo") String orderNo,
            @Param("status") Integer status
    );
    // 平台财务管理
    // 管理员财务：按日期范围统计 - 使用实付金额
    @Select("SELECT COUNT(*) AS orderCount, " +
            "IFNULL(SUM(IFNULL(final_price, total_price)), 0) AS totalAmount " +
            "FROM `order` " +
            "WHERE status = 4 " +
            "AND create_time BETWEEN #{start} AND #{end}")
    Map<String, Object> adminFinanceStatistic(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
    // 管理员统计：今日营业额 - 使用实付金额
    @Select("SELECT IFNULL(SUM(IFNULL(final_price, total_price)), 0) FROM `order` " +
            "WHERE status=4 AND DATE(create_time)=CURDATE()")
    BigDecimal adminTodayAmount();
    // 管理员统计：本月营业额 - 使用实付金额
    @Select("SELECT IFNULL(SUM(IFNULL(final_price, total_price)), 0) FROM `order` " +
            "WHERE status=4 AND YEAR(create_time)=YEAR(NOW()) AND MONTH(create_time)=MONTH(NOW())")
    BigDecimal adminMonthAmount();
    // 管理员统计：总订单数
    @Select("SELECT COUNT(*) FROM `order`")
    int countAll();
    // 管理员7日趋势 - 使用实付金额
    @Select("SELECT DATE(create_time) AS date, " +
            "COUNT(*) AS orderCount, " +
            "IFNULL(SUM(IFNULL(final_price, total_price)), 0) AS sales " +
            "FROM `order` " +
            "WHERE status=4 " +
            "AND create_time >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) " +
            "GROUP BY DATE(create_time) " +
            "ORDER BY date ASC")
    List<Map<String, Object>> admin7DayTrend();

    /**
     * 根据用户ID查询手机号
     */
    @Select("SELECT phone FROM `user` WHERE id = #{userId}")
    String getUserPhoneByUserId(@Param("userId") Long userId);

    /**
     * 新增订单商品明细
     */
    @Insert("INSERT INTO order_goods(order_id,goods_id,goods_name,num,price) " +
            "VALUES(#{orderId},#{goodsId},#{goodsName},#{num},#{price})")
    void insertOrderGoods(
            @Param("orderId") Long orderId,
            @Param("goodsId") Long goodsId,
            @Param("goodsName") String goodsName,
            @Param("num") Integer num,
            @Param("price") BigDecimal price
    );

    /**
     * 根据订单ID查询该订单所有商品明细（核心：后续查单个订单商品）
     */
    @Select("SELECT * FROM order_goods WHERE order_id = #{orderId}")
    List<Map<String,Object>> getOrderGoodsByOrderId(@Param("orderId") Long orderId);

    // 订单详情：商家绑定用户电话 + 骑手姓名电话
    @Select("SELECT " +
            "merchant.phone AS shopPhone, " +
            "ru.name AS riderName, " +
            "ru.phone AS riderPhone " +
            "FROM `order` o " +
            "LEFT JOIN shop s ON o.shop_id = s.id " +
            "LEFT JOIN user_shop_bind usb ON s.id = usb.shop_id " +
            "LEFT JOIN `user` merchant ON usb.user_id = merchant.id " +
            "LEFT JOIN `user` ru ON o.rider_id = ru.id " +
            "WHERE o.id = #{orderId}")
    Map<String, Object> getOrderExtraInfo(@Param("orderId") Long orderId);

}