package org.example.mapper;
import org.example.entity.Order;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
public interface OrderMapper {
    @Insert("insert into `order`(order_no,user_id,shop_id,total_price,address,status,user_lng,user_lat) values(#{orderNo},#{userId},#{shopId},#{totalPrice},#{address},#{status},#{userLng},#{userLat})")
    int insert(Order order);
    @Select("select * from `order` where user_id=#{userId}")
    List<Order> listByUserId(Long userId);
    @Select("select * from `order` where shop_id=#{shopId}")
    List<Order> listByShopId(Long shopId);
    @Select("select * from `order` where status=1")
    List<Order> listWaitTake();
    @Update("update `order` set status=#{status} where id=#{id}")
    int updateStatus(Long id, Integer status);
}