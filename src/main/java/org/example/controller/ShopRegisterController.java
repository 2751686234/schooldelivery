package org.example.controller;

import lombok.var;
import org.example.entity.Shop;
import org.example.entity.User;
import org.example.mapper.ShopMapper;
import org.example.mapper.UserMapper;
import org.example.service.UserService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Map;

@RestController
@RequestMapping("/shop")
public class ShopRegisterController {

    @Resource
    private UserService userService;
    @Resource
    private UserMapper userMapper;
    @Resource
    private ShopMapper shopMapper;
    @Resource
    private DataSource dataSource;

    @PostMapping("/register")
    public Result register(@RequestBody Map<String, Object> data) {
        try {
            String username = (String) data.get("username");
            String password = (String) data.get("password");
            String name = (String) data.get("name");
            String phone = (String) data.get("phone");
            String shopName = (String) data.get("shopName");
            String shopPhone = (String) data.get("shopPhone");
            String shopAddress = (String) data.get("shopAddress");
            Double lng = data.get("lng") != null ? Double.valueOf(data.get("lng").toString()) : null;
            Double lat = data.get("lat") != null ? Double.valueOf(data.get("lat").toString()) : null;
            String businessTime = (String) data.get("businessTime");
            String desc = (String) data.get("desc");

            // 1. 创建用户 (role=2 商家)
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setName(name);
            user.setPhone(phone);
            user.setRole(2);
            user.setAddress(shopAddress != null ? shopAddress : "");
            user.setStatus(1);
            userService.register(user);

            // 获取刚插入的用户ID
            User savedUser = userMapper.getByUsername(username);
            if (savedUser == null) {
                return Result.error("创建用户失败");
            }
            Long userId = savedUser.getId();

            // 2. 创建店铺
            Shop shop = new Shop();
            shop.setName(shopName);
            shop.setUserId(userId);
            shop.setLng(lng);
            shop.setLat(lat);
            shop.setStatus(1);
            shopMapper.insert(shop);

            // 获取店铺ID
            Long shopId;
            try (Connection conn = dataSource.getConnection()) {
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT id FROM shop WHERE user_id = ? ORDER BY id DESC LIMIT 1");
                ps.setLong(1, userId);
                var rs = ps.executeQuery();
                if (rs.next()) {
                    shopId = rs.getLong("id");
                } else {
                    return Result.error("创建店铺失败");
                }
            }

            // 3. 绑定 user_shop_bind
            try (Connection conn = dataSource.getConnection()) {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO user_shop_bind(user_id, shop_id, is_default) VALUES(?,?,1)");
                ps.setLong(1, userId);
                ps.setLong(2, shopId);
                ps.executeUpdate();
            }

            // 4. 创建 shop_setting
            try (Connection conn = dataSource.getConnection()) {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO shop_setting(shop_id,name,phone,address,business_time,description,start_price,delivery_fee,delivery_range,auto_accept) " +
                                "VALUES(?,?,?,?,?,?,0,0,'1000',0)");
                ps.setLong(1, shopId);
                ps.setString(2, shopName);
                ps.setString(3, shopPhone != null ? shopPhone : phone);
                ps.setString(4, shopAddress != null ? shopAddress : "");
                ps.setString(5, businessTime != null ? businessTime : "09:00-22:00");
                ps.setString(6, desc != null ? desc : "");
                ps.executeUpdate();
            }

            return Result.success("注册成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("注册失败：" + e.getMessage());
        }
    }
}