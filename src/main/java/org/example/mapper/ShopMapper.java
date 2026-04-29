package org.example.mapper;
import org.apache.ibatis.annotations.Delete;
import org.example.entity.Shop;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

/**
 * ShopMapper接口 - 商家数据访问层接口
 * 定义了商家相关的数据库操作方法，包括增删改查等功能
 */
public interface ShopMapper {
    /**
     * 新增商家信息
     * @param shop 商家实体对象，包含商家名称、logo、经纬度等信息
     * @return 影响的行数，成功插入返回1
     */
    // 新增时带上 user_id
    @Insert("insert into shop(name,logo,lng,lat,user_id) values(#{name},#{logo},#{lng},#{lat},#{userId})")
    int insert(Shop shop);

    /**
     * 查询所有商家信息
     * 关联查询商家对应的用户信息，包括用户名、姓名和电话
     * @return 商家列表，每个商家对象包含商家基本信息和对应的用户信息
     */
    // ====================== 【关联查询商家信息】 ======================
    @Select("SELECT s.*, u.username AS merchantUsername, u.name AS merchantName, u.phone AS merchantPhone " +
            "FROM shop s LEFT JOIN `user` u ON s.user_id = u.id")
    List<Shop> list();

    /**
     * 更新商家状态
     * @param id 商家ID
     * @param status 新的状态值
     * @return 影响的行数，成功更新返回1
     */
    // 修改状态
    @Update("update shop set status=#{status} where id=#{id}")
    int updateStatus(Long id, Integer status);

    /**
     * 根据关键词搜索商家信息
     * 关联查询商家对应的用户信息，并支持商家名称模糊搜索
     * @param key 搜索关键词
     * @return 匹配的商家列表，每个商家对象包含商家基本信息和对应的用户信息
     */
    // ====================== 【搜索也关联查询】 ======================
    @Select("SELECT s.*, u.username AS merchantUsername, u.name AS merchantName, u.phone AS merchantPhone " +
            "FROM shop s LEFT JOIN `user` u ON s.user_id = u.id " +
            "WHERE s.name LIKE CONCAT('%',#{key},'%')")
    List<Shop> listByKey(String key);

    /**
     * 更新商家信息
     * @param shop 商家实体对象，包含要更新的商家信息
     * @return 影响的行数，成功更新返回1
     */
    // 编辑时带上 user_id
    @Update("update shop set name=#{name}, logo=#{logo}, lng=#{lng}, lat=#{lat}, user_id=#{userId} where id=#{id}")
    int update(Shop shop);

    /**
     * 删除商家信息
     * @param id 要删除的商家ID
     * @return 影响的行数，成功删除返回1
     */
    // 删除
    @Delete("delete from shop where id=#{id}")
    int delete(Long id);
    // 查询所有营业中的店铺（status=1）
    @Select("SELECT s.*, u.username AS merchantUsername, u.name AS merchantName, u.phone AS merchantPhone " +
            "FROM shop s LEFT JOIN `user` u ON s.user_id = u.id WHERE s.status = 1")
    List<Shop> listOpenShops();
}