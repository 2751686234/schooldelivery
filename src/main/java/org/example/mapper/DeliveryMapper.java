package org.example.mapper;
import org.example.entity.Delivery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
public interface DeliveryMapper {
    @Insert("insert into delivery(order_id,delivery_user_id,lng,lat) values(#{orderId},#{deliveryUserId},#{lng},#{lat})")
    int insert(Delivery delivery);
    @Select("select * from delivery where delivery_user_id=#{userId}")
    List<Delivery> listByCourier(Long userId);
    @Update("update delivery set lng=#{lng},lat=#{lat},status=#{status} where id=#{id}")
    int updateLocation(Delivery delivery);
}