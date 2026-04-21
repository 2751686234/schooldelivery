package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.entity.Shop;
import org.example.entity.UserShopBind;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface UserShopBindMapper extends BaseMapper<UserShopBind> {

    @Select("SELECT s.* FROM shop s JOIN user_shop_bind usb ON s.id=usb.shop_id WHERE usb.user_id=#{userId}")
    List<Shop> selectShopListByUserId(@Param("userId") Long userId);

    @Select("SELECT s.* FROM shop s JOIN user_shop_bind usb ON s.id=usb.shop_id WHERE usb.user_id=#{userId} AND usb.is_default=1 LIMIT 1")
    Shop selectDefaultShopByUserId(@Param("userId") Long userId);

    @Select("SELECT COUNT(*) FROM user_shop_bind WHERE user_id=#{userId} AND shop_id=#{shopId}")
    int checkShopBelongToMerchant(@Param("userId") Long userId, @Param("shopId") Long shopId);
}