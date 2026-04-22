package org.example.mapper;
import org.example.entity.Cart;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface CartMapper {

    // 🔥 把 food_id 改成 goods_id
    @Insert("insert into cart(user_id, goods_id, shop_id, num) values(#{userId},#{goodsId},#{shopId},#{num})")
    int insert(Cart cart);

    @Select("select * from cart where user_id=#{userId}")
    List<Cart> listByUserId(Long userId);

    @Delete("delete from cart where user_id=#{userId}")
    void clearByUserId(Long userId);

    @Delete("delete from cart where id=#{id}")
    int deleteById(Long id);

    @Delete("delete from cart where user_id=#{userId} and shop_id != #{shopId}")
    void clearOtherShop(Long userId, Long shopId);
}