package org.example.mapper;
import org.example.entity.Cart;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface CartMapper {
    @Insert("insert into cart(user_id,food_id,shop_id,num) values(#{userId},#{foodId},#{shopId},#{num})")
    int insert(Cart cart);

    @Select("select * from cart where user_id=#{userId}")
    List<Cart> listByUserId(Long userId);

    @Delete("delete from cart where user_id=#{userId}")
    void clearByUserId(Long userId);

    //删除购物车单条记录
    @Delete("delete from cart where id=#{id}")
    int deleteById(Long id);
}