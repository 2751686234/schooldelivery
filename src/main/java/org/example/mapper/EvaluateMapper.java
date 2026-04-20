package org.example.mapper;
import org.example.entity.Evaluate;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import java.util.List;
public interface EvaluateMapper {
    @Insert("insert into evaluate(order_id,user_id,shop_id,score,content) values(#{orderId},#{userId},#{shopId},#{score},#{content})")
    int insert(Evaluate evaluate);
    @Select("select * from evaluate where shop_id=#{shopId}")
    List<Evaluate> listByShopId(Long shopId);
}