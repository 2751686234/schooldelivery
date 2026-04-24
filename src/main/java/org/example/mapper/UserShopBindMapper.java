package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.entity.Shop;
import org.example.entity.UserShopBind;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 用户店铺绑定映射接口
 * 继承BaseMapper，提供基本的CRUD操作
 * 使用@Mapper注解标记为MyBatis的映射接口
 */
@Mapper
public interface UserShopBindMapper extends BaseMapper<UserShopBind> {

    /**
     * 根据用户ID查询店铺列表
     * @param userId 用户ID
     * @return 该用户绑定的所有店铺列表
     */
    @Select("SELECT s.* FROM shop s JOIN user_shop_bind usb ON s.id=usb.shop_id WHERE usb.user_id=#{userId}")
    List<Shop> selectShopListByUserId(@Param("userId") Long userId);

    /**
     * 根据用户ID查询默认店铺
     * @param userId 用户ID
     * @return 该用户的默认店铺，如果没有则返回null
     */
    @Select("SELECT s.* FROM shop s JOIN user_shop_bind usb ON s.id=usb.shop_id WHERE usb.user_id=#{userId} AND usb.is_default=1 LIMIT 1")
    Shop selectDefaultShopByUserId(@Param("userId") Long userId);

    /**
     * 检查店铺是否属于指定用户
     * @param userId 用户ID
     * @param shopId 店铺ID
     * @return 如果店铺属于该用户返回1，否则返回0
     */
    @Select("SELECT COUNT(*) FROM user_shop_bind WHERE user_id=#{userId} AND shop_id=#{shopId}")
    int checkShopBelongToMerchant(@Param("userId") Long userId, @Param("shopId") Long shopId);
}