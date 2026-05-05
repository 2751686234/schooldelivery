package org.example.mapper;
import org.example.entity.Evaluate;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import java.util.List;
/**
 * 评价数据访问接口
 * 该接口用于处理与评价相关的数据库操作，包括添加评价和查询评价
 */
public interface EvaluateMapper {
    /**
     * 添加一条评价记录到数据库
     * @param evaluate 包含评价信息的对象，包含订单ID、用户ID、店铺ID、评分和评价内容
     * @return 受影响的行数，成功插入则返回1
     */
    @Insert("insert into evaluate(order_id,user_id,shop_id,score,content) values(#{orderId},#{userId},#{shopId},#{score},#{content})")
    int insert(Evaluate evaluate);
    /**
     * 根据店铺ID查询该店铺的所有评价记录
     * @param shopId 店铺ID，用于筛选特定店铺的评价
     * @return 评价列表，包含该店铺的所有评价信息
     */
    @Select("select * from evaluate where shop_id=#{shopId}")
    List<Evaluate> listByShopId(Long shopId);
    /**
     * 根据订单ID查询该订单的评价记录
     * @param orderId 订单ID，用于筛选特定订单的评价
     * @return 评价列表，包含该订单的所有评价信息
     */
    @Select("select * from evaluate where order_id=#{orderId}")
    List<Evaluate> listByOrderId(Long orderId);
}