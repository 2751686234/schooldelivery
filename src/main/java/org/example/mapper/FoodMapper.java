package org.example.mapper;
import org.example.entity.Food;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface FoodMapper {
    @Insert("insert into food(shop_id,name,price,pic) values(#{shopId},#{name},#{price},#{pic})")
    int insert(Food food);

    @Select("select * from food where shop_id=#{shopId}")
    List<Food> listByShopId(Long shopId);

    @Update("update food set name=#{name}, price=#{price}, status=#{status} where id=#{id}")
    int update(Food food);

    @Delete("delete from food where id=#{id}")
    int delete(Long id);

    @Select("select * from food where id = #{id}")
    Food selectById(Long foodId);
}