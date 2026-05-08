package org.example.controller;

import org.example.entity.UserCoupon;
import org.example.mapper.UserCouponMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/coupon")
public class UserCouponController {

    @Resource
    private UserCouponMapper userCouponMapper;

    @Resource
    private DataSource dataSource;

    // 获取用户在当前店铺的可用优惠券
    @GetMapping("/list")
    public Result list(@RequestParam Long userId, @RequestParam Long shopId) {
        List<UserCoupon> list = userCouponMapper.listByUserAndShop(userId, shopId);
        return Result.success(list);
    }

    // 查看店铺所有可领取的优惠券
    @GetMapping("/available")
    public Result available(@RequestParam Long shopId, @RequestParam Long userId) {
        List<Map<String, Object>> result = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM coupon WHERE shop_id=?");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                long couponId = rs.getLong("id");
                // 检查用户是否已领取
                int count = userCouponMapper.countByUserAndCoupon(userId, couponId);
                Map<String, Object> map = new HashMap<>();
                map.put("id", couponId);
                map.put("name", rs.getString("name"));
                map.put("type", rs.getString("type"));
                map.put("value", rs.getDouble("value"));
                map.put("count", rs.getInt("count"));
                map.put("claimed", count > 0);
                result.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.success(result);
    }

    // 领取优惠券
    @PostMapping("/claim")
    public Result claim(@RequestBody Map<String, Object> data) {
        try {
            Long userId = Long.valueOf(data.get("userId").toString());
            Long couponId = Long.valueOf(data.get("couponId").toString());

            // 检查是否已领取
            int count = userCouponMapper.countByUserAndCoupon(userId, couponId);
            if (count > 0) {
                return Result.error("您已领取过此优惠券");
            }

            // 查询优惠券信息
            try (Connection conn = dataSource.getConnection()) {
                // 先检查剩余数量
                PreparedStatement checkPs = conn.prepareStatement(
                        "SELECT remaining FROM coupon WHERE id=? AND remaining > 0");
                checkPs.setLong(1, couponId);
                ResultSet checkRs = checkPs.executeQuery();
                if (!checkRs.next()) {
                    return Result.error("优惠券已被领完");
                }

                PreparedStatement ps = conn.prepareStatement("SELECT * FROM coupon WHERE id=?");
                ps.setLong(1, couponId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    UserCoupon uc = new UserCoupon();
                    uc.setUserId(userId);
                    uc.setCouponId(couponId);
                    uc.setShopId(rs.getLong("shop_id"));
                    uc.setName(rs.getString("name"));
                    uc.setType(rs.getString("type"));
                    uc.setValue(rs.getBigDecimal("value"));
                    uc.setStatus(0);
                    userCouponMapper.insert(uc);

                    // 扣减剩余数量
                    PreparedStatement updatePs = conn.prepareStatement(
                            "UPDATE coupon SET remaining = remaining - 1 WHERE id=? AND remaining > 0");
                    updatePs.setLong(1, couponId);
                    updatePs.executeUpdate();

                    return Result.success("领取成功");
                }
                return Result.error("优惠券不存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("领取失败");
        }
    }
}