package org.example.mapper;
import org.example.entity.Evaluate;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 评价数据访问接口
 */
@Mapper
public interface EvaluateMapper {

    // 添加评价
    @Insert("insert into evaluate(order_id,user_id,shop_id,score,content,type) " +
            "values(#{orderId},#{userId},#{shopId},#{score},#{content},#{type})")
    int insert(Evaluate evaluate);

    // 查询店铺评价（带用户名）
    @Select("SELECT e.*, u.name AS username FROM evaluate e " +
            "LEFT JOIN `user` u ON e.user_id = u.id " +
            "WHERE e.shop_id=#{shopId} ORDER BY e.create_time DESC")
    List<Evaluate> listByShopId(Long shopId);

    // 查询某个订单的所有评价（带用户名）
    @Select("SELECT e.*, u.name AS username FROM evaluate e " +
            "LEFT JOIN `user` u ON e.user_id = u.id " +
            "WHERE e.order_id=#{orderId} ORDER BY e.create_time ASC")
    List<Evaluate> listByOrderId(Long orderId);

    // 查询某个用户对某个订单的评价
    @Select("SELECT e.*, u.name AS username FROM evaluate e " +
            "LEFT JOIN `user` u ON e.user_id = u.id " +
            "WHERE e.order_id=#{orderId} AND e.user_id=#{userId} ORDER BY e.create_time ASC")
    List<Evaluate> listByOrderAndUser(@Param("orderId") Long orderId, @Param("userId") Long userId);

    // 检查某个订单是否有首次评价
    @Select("SELECT COUNT(*) FROM evaluate WHERE order_id=#{orderId} AND user_id=#{userId} AND type=1")
    int countFirstEvaluate(@Param("orderId") Long orderId, @Param("userId") Long userId);

    // 检查某个订单是否有任何评价
    @Select("SELECT COUNT(*) FROM evaluate WHERE order_id=#{orderId} AND user_id=#{userId}")
    int countByOrderAndUser(@Param("orderId") Long orderId, @Param("userId") Long userId);

    // 根据ID查询评价
    @Select("SELECT * FROM evaluate WHERE id=#{id}")
    Evaluate getById(@Param("id") Long id);

    //删除评价
    @Delete("DELETE FROM evaluate WHERE id=#{id} AND user_id=#{userId}")
    int deleteById(@Param("id") Long id, @Param("userId") Long userId);
}