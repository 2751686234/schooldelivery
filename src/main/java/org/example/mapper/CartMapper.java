package org.example.mapper;
import org.example.entity.Cart;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 购物车数据访问接口
 * 定义了与购物车相关的数据库操作方法
 */
public interface CartMapper {

    /**
     * 向购物车中添加商品
     * @param cart 包含用户ID、商品ID、商店ID和商品数量的购物车对象
     * @return 影响的行数，表示插入是否成功
     */
    @Insert("insert into cart(user_id, goods_id, shop_id, num) values(#{userId},#{goodsId},#{shopId},#{num})")
    int insert(Cart cart);

    /**
     * 根据用户ID查询购物车中的所有商品
     * @param userId 用户ID
     * @return 该用户购物车中的所有商品列表
     */
    @Select("select * from cart where user_id=#{userId}")
    List<Cart> listByUserId(Long userId);

    /**
     * 清空指定用户的购物车
     * @param userId 用户ID
     */
    @Delete("delete from cart where user_id=#{userId}")
    void clearByUserId(Long userId);

    /**
     * 根据购物车ID删除商品
     * @param id 购物车项ID
     * @return 影响的行数，表示删除是否成功
     */
    @Delete("delete from cart where id=#{id}")
    int deleteById(Long id);

    /**
     * 清空用户购物车中除指定商店外的所有商品
     * @param userId 用户ID
     * @param shopId 要保留的商店ID
     */
    @Delete("delete from cart where user_id=#{userId} and shop_id != #{shopId}")
    void clearOtherShop(Long userId, Long shopId);

    /**
     * 根据用户ID和商品ID查询购物车项
     * @param userId 用户ID
     * @param goodsId 商品ID
     * @return 匹配的购物车项，如果不存在则返回null
     */
    @Select("select * from cart where user_id=#{userId} and goods_id=#{goodsId}")
    Cart getByUserAndGoods(@Param("userId") Long userId, @Param("goodsId") Long goodsId);

    /**
     * 增加购物车中指定商品的数量
     * @param id 购物车项ID
     * @param num 要增加的数量
     */
    @Update("update cart set num = num + #{num} where id=#{id}")
    void addNum(@Param("id") Long id, @Param("num") Integer num);
}