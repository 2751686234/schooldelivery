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

/**
 * 商家营销活动控制器
 * 提供优惠券和满减活动的管理功能，包括增删改查等操作
 */
@RestController
@RequestMapping("/shop/marketing")
public class ShopMarketingController {

    // 用户店铺绑定服务，用于获取用户默认店铺信息
    @Resource
    private UserShopBindService userShopBindService;
    // 数据源，用于数据库连接操作
    @Autowired
    private DataSource dataSource;

    // ==================== 优惠券 ====================
    @GetMapping("/coupon/list")
    public Result couponList(@RequestParam Long userId) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM coupon WHERE shop_id=?");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getLong("id"));
                map.put("name", rs.getString("name"));
                map.put("type", rs.getString("type"));
                map.put("value", rs.getDouble("value"));
                map.put("count", rs.getInt("count"));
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

        try (Connection conn = dataSource.getConnection()) {
            String sql = "INSERT INTO coupon(shop_id,name,type,value,count) VALUES(?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, shopId);
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setDouble(4, value);
            ps.setInt(5, count);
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

        try (Connection conn = dataSource.getConnection()) {
            String sql = "UPDATE coupon SET name=?,type=?,value=?,count=? WHERE id=? AND shop_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.setDouble(3, value);
            ps.setInt(4, count);
            ps.setLong(5, id);
            ps.setLong(6, shopId);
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