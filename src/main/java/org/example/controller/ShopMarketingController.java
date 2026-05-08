package org.example.controller;

import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shop/marketing")
public class ShopMarketingController {

    @Resource
    private UserShopBindService userShopBindService;
    @Autowired
    private DataSource dataSource;

    // ==================== 优惠券 ====================

    @GetMapping("/coupon/list")
    public Result couponList(@RequestParam Long userId) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT c.*, (c.count - IFNULL(uc.claimed, 0)) AS remaining_actual " +
                            "FROM coupon c " +
                            "LEFT JOIN (SELECT coupon_id, COUNT(*) AS claimed FROM user_coupon GROUP BY coupon_id) uc ON c.id = uc.coupon_id " +
                            "WHERE c.shop_id=?");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getLong("id"));
                map.put("name", rs.getString("name"));
                map.put("type", rs.getString("type"));
                map.put("value", rs.getDouble("value"));
                map.put("minAmount", rs.getDouble("min_amount"));
                map.put("count", rs.getInt("count"));
                map.put("remaining", rs.getInt("remaining_actual"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.success(list);
    }

    @PostMapping("/coupon/add")
    public Result couponAdd(@RequestBody Map<String, Object> map) {
        Long userId = Long.valueOf(map.get("userId").toString());
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();

        String name = map.get("name").toString();
        String type = map.get("type").toString();
        Double value = Double.valueOf(map.get("value").toString());
        Integer count = Integer.valueOf(map.get("count").toString());
        Double minAmount = map.get("minAmount") != null ? Double.valueOf(map.get("minAmount").toString()) : 0.0;

        try (Connection conn = dataSource.getConnection()) {
            String sql = "INSERT INTO coupon(shop_id,name,type,value,min_amount,count,remaining) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, shopId);
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setDouble(4, value);
            ps.setDouble(5, minAmount);
            ps.setInt(6, count);
            ps.setInt(7, count); // 剩余数量初始等于发放数量
            ps.executeUpdate();
            return Result.success("添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("添加失败");
        }
    }

    @PostMapping("/coupon/update")
    public Result couponUpdate(@RequestBody Map<String, Object> map) {
        Long userId = Long.valueOf(map.get("userId").toString());
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        Long id = Long.valueOf(map.get("id").toString());

        String name = map.get("name").toString();
        String type = map.get("type").toString();
        Double value = Double.valueOf(map.get("value").toString());
        Integer count = Integer.valueOf(map.get("count").toString());
        Double minAmount = map.get("minAmount") != null ? Double.valueOf(map.get("minAmount").toString()) : 0.0;

        try (Connection conn = dataSource.getConnection()) {
            // 更新时，剩余数量也要重新计算：新count - 已领取数量
            String sql = "UPDATE coupon SET name=?,type=?,value=?,min_amount=?,count=?,remaining=? WHERE id=? AND shop_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.setDouble(3, value);
            ps.setDouble(4, minAmount);
            ps.setInt(5, count);
            // 已领取数量
            PreparedStatement psClaimed = conn.prepareStatement("SELECT COUNT(*) FROM user_coupon WHERE coupon_id=?");
            psClaimed.setLong(1, id);
            ResultSet rs = psClaimed.executeQuery();
            int claimed = rs.next() ? rs.getInt(1) : 0;
            int remaining = Math.max(0, count - claimed);
            ps.setInt(6, remaining);
            ps.setLong(7, id);
            ps.setLong(8, shopId);
            ps.executeUpdate();
            return Result.success("修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改失败");
        }
    }

    @GetMapping("/coupon/delete")
    public Result couponDelete(@RequestParam Long userId, @RequestParam Long id) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        try (Connection conn = dataSource.getConnection()) {
            String sql = "DELETE FROM coupon WHERE id=? AND shop_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.setLong(2, shopId);
            ps.executeUpdate();
            return Result.success("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除失败");
        }
    }

    // ==================== 满减 ====================
    @GetMapping("/discount/list")
    public Result discountList(@RequestParam Long userId) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM discount WHERE shop_id=?");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getLong("id"));
                map.put("name", rs.getString("name"));
                map.put("condition", rs.getDouble("condition_price"));
                map.put("discount", rs.getDouble("discount"));
                map.put("status", rs.getInt("status"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.success(list);
    }

    @PostMapping("/discount/add")
    public Result discountAdd(@RequestBody Map<String, Object> map) {
        Long userId = Long.valueOf(map.get("userId").toString());
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();

        String name = map.get("name").toString();
        Double condition = Double.valueOf(map.get("condition").toString());
        Double discount = Double.valueOf(map.get("discount").toString());
        Integer status = Integer.valueOf(map.get("status").toString());

        try (Connection conn = dataSource.getConnection()) {
            String sql = "INSERT INTO discount(shop_id,name,condition_price,discount,status) VALUES(?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, shopId);
            ps.setString(2, name);
            ps.setDouble(3, condition);
            ps.setDouble(4, discount);
            ps.setInt(5, status);
            ps.executeUpdate();
            return Result.success("添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("添加失败");
        }
    }

    @PostMapping("/discount/update")
    public Result discountUpdate(@RequestBody Map<String, Object> map) {
        Long userId = Long.valueOf(map.get("userId").toString());
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        Long id = Long.valueOf(map.get("id").toString());

        String name = map.get("name").toString();
        Double condition = Double.valueOf(map.get("condition").toString());
        Double discount = Double.valueOf(map.get("discount").toString());
        Integer status = Integer.valueOf(map.get("status").toString());

        try (Connection conn = dataSource.getConnection()) {
            String sql = "UPDATE discount SET name=?,condition_price=?,discount=?,status=? WHERE id=? AND shop_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, condition);
            ps.setDouble(3, discount);
            ps.setInt(4, status);
            ps.setLong(5, id);
            ps.setLong(6, shopId);
            ps.executeUpdate();
            return Result.success("修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改失败");
        }
    }

    @GetMapping("/discount/delete")
    public Result discountDelete(@RequestParam Long userId, @RequestParam Long id) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        try (Connection conn = dataSource.getConnection()) {
            String sql = "DELETE FROM discount WHERE id=? AND shop_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.setLong(2, shopId);
            ps.executeUpdate();
            return Result.success("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除失败");
        }
    }
}