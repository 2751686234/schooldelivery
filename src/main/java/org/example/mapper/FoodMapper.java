package org.example.mapper;
import org.example.entity.Food;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * FoodMapper接口，用于定义与数据库中food表相关的操作方法
 * 该接口使用了MyBatis的注解来映射SQL语句
 */
public interface FoodMapper {
    /**
     * 向food表中插入一条新的食品记录
     * @param food 包含食品信息的对象
     * @return 受影响的行数
     */
    @Insert("insert into food(shop_id,name,price,pic) values(#{shopId},#{name},#{price},#{pic})")
    int insert(Food food);

    /**
     * 根据店铺ID查询该店铺下的所有食品
     * @param shopId 店铺ID
     * @return 食品列表
     */
    @Select("select * from food where shop_id=#{shopId}")
    List<Food> listByShopId(Long shopId);

    /**
     * 更新食品信息
     * @param food 包含更新后食品信息的对象
     * @return 受影响的行数
     */
    @Update("update food set name=#{name}, price=#{price}, status=#{status} where id=#{id}")
    int update(Food food);

    /**
     * 根据ID删除食品记录
     * @param id 要删除的食品ID
     * @return 受影响的行数
     */
    @Delete("delete from food where id=#{id}")
    int delete(Long id);

    /**
     * 根据ID查询食品信息
     * @param foodId 食品ID
     * @return 食品对象
     */
    @Select("select * from food where id = #{id}")
    Food selectById(Long foodId);
}