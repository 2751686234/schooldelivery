package org.example.mapper;
import org.example.entity.Delivery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
/**
 * 配送数据访问接口
 * 定义了与配送相关的数据库操作方法
 */
public interface DeliveryMapper {
    /**
     * 添加配送记录
     * @param delivery 配送信息实体
     * @return 影响的行数
     */
    @Insert("insert into delivery(order_id,delivery_user_id,lng,lat) values(#{orderId},#{deliveryUserId},#{lng},#{lat})")
    int insert(Delivery delivery);
    /**
     * 根据配送员ID查询配送记录列表
     * @param userId 配送员用户ID
     * @return 配送记录列表
     */
    @Select("select * from delivery where delivery_user_id=#{userId}")
    List<Delivery> listByCourier(Long userId);
    /**
     * 更新配送位置和状态
     * @param delivery 包含更新信息的配送实体
     * @return 影响的行数
     */
    @Update("update delivery set lng=#{lng},lat=#{lat},status=#{status} where id=#{id}")
    int updateLocation(Delivery delivery);
}