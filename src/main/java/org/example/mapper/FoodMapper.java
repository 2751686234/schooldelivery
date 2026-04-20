package org.example.mapper;
import org.example.entity.Food;
import org.apache.ibatis.annotations.*;
import java.util.List;
public interface FoodMapper {
    @Insert("insert into food(shop_id,name,price,stock,pic) values(#{shopId},#{name},#{price},#{stock},#{pic})")
    int insert(Food food);
    @Select("select * from food where shop_id=#{shopId}")
    List<Food> listByShopId(Long shopId);
    @Update("update food set name=#{name},price=#{price},status=#{status} where id=#{id}")
    int update(Food food);
    @Delete("delete from food where id=#{id}")
    int delete(Long id);
/**
 * 根据食品ID查询食品信息
 * @param foodId 食品的ID，用于查询指定食品的详细信息
 * @return 返回查询到的Food对象，包含食品的所有信息
 */
    @Select("select * from food where id = #{id}")
    Food selectById(Long foodId);
}