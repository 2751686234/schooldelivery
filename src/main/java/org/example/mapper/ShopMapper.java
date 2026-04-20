package org.example.mapper;
import org.example.entity.Shop;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

public interface ShopMapper {
    @Insert("insert into shop(name,logo,lng,lat) values(#{name},#{logo},#{lng},#{lat})")
    int insert(Shop shop);

    @Select("select * from shop")
    List<Shop> list();

    // 修改店铺状态（营业/歇业）
    @Update("update shop set status=#{status} where id=#{id}")
    int updateStatus(Long id, Integer status);
}