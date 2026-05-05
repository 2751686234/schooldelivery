package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.entity.UserCoupon;
import java.util.List;

@Mapper
public interface UserCouponMapper {

    // 查询用户某个店铺的可用优惠券
    @Select("SELECT * FROM user_coupon WHERE user_id=#{userId} AND shop_id=#{shopId} AND status=0")
    List<UserCoupon> listByUserAndShop(@Param("userId") Long userId, @Param("shopId") Long shopId);

    // 领取优惠券
    @Insert("INSERT INTO user_coupon(user_id,coupon_id,shop_id,name,type,value,status) " +
            "VALUES(#{userId},#{couponId},#{shopId},#{name},#{type},#{value},0)")
    int insert(UserCoupon userCoupon);

    // 检查是否已领取
    @Select("SELECT COUNT(*) FROM user_coupon WHERE user_id=#{userId} AND coupon_id=#{couponId}")
    int countByUserAndCoupon(@Param("userId") Long userId, @Param("couponId") Long couponId);

    // 使用优惠券（标记为已使用）
    @Update("UPDATE user_coupon SET status=1, use_time=NOW() WHERE id=#{id} AND status=0")
    int useCoupon(@Param("id") Long id);

    // 根据ID查询
    @Select("SELECT * FROM user_coupon WHERE id=#{id}")
    UserCoupon getById(@Param("id") Long id);
}