package org.example.mapper;
import org.example.entity.Order;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderMapper {

    @Insert("insert into `order`(order_no,user_id,shop_id,total_price,address,status,user_lng,user_lat,create_time) values(#{orderNo},#{userId},#{shopId},#{totalPrice},#{address},#{status},#{userLng},#{userLat},now())")
    int insert(Order order);

    @Select("SELECT o.*, s.name AS shopName FROM `order` o LEFT JOIN shop s ON o.shop_id = s.id WHERE o.user_id=#{userId} AND o.user_deleted=0 ORDER BY o.create_time DESC")
    List<Order> listByUserIdAndNotDeleted(Long userId);

    @Select("SELECT " +
            "o.id, o.order_no, o.total_price, o.address, o.status, o.create_time, " +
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

    // 统计时间段内已完成订单收入
    @Select("SELECT IFNULL(SUM(total_price), 0) FROM `order` " +
            "WHERE shop_id=#{shopId} " +
            "AND create_time BETWEEN #{start} AND #{end} " +
            "AND status=4")
    BigDecimal getIncomeByDate(@Param("shopId") Long shopId,
                               @Param("start") LocalDateTime start,
                               @Param("end") LocalDateTime end);

    // 统计时间段内订单数量
    @Select("SELECT COUNT(*) FROM `order` " +
            "WHERE shop_id=#{shopId} " +
            "AND create_time BETWEEN #{start} AND #{end} " +
            "AND status=4")
    Integer getOrderCountByDate(@Param("shopId") Long shopId,
                                @Param("start") LocalDateTime start,
                                @Param("end") LocalDateTime end);
}