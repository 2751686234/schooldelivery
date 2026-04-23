package org.example.mapper;
import org.apache.ibatis.annotations.Delete;
import org.example.entity.Shop;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

public interface ShopMapper {
    // 新增时带上 user_id
    @Insert("insert into shop(name,logo,lng,lat,user_id) values(#{name},#{logo},#{lng},#{lat},#{userId})")
    int insert(Shop shop);

    // ====================== 【关联查询商家信息】 ======================
    @Select("SELECT s.*, u.username AS merchantUsername, u.name AS merchantName, u.phone AS merchantPhone " +
            "FROM shop s LEFT JOIN `user` u ON s.user_id = u.id")
    List<Shop> list();

    // 修改状态
    @Update("update shop set status=#{status} where id=#{id}")
    int updateStatus(Long id, Integer status);

    // ====================== 【搜索也关联查询】 ======================
    @Select("SELECT s.*, u.username AS merchantUsername, u.name AS merchantName, u.phone AS merchantPhone " +
            "FROM shop s LEFT JOIN `user` u ON s.user_id = u.id " +
            "WHERE s.name LIKE CONCAT('%',#{key},'%')")
    List<Shop> listByKey(String key);

    // 编辑时带上 user_id
    @Update("update shop set name=#{name}, logo=#{logo}, lng=#{lng}, lat=#{lat}, user_id=#{userId} where id=#{id}")
    int update(Shop shop);

    // 删除
    @Delete("delete from shop where id=#{id}")
    int delete(Long id);
}