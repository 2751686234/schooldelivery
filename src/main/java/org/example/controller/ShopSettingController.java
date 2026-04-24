package org.example.controller;

import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/shop/setting")
public class ShopSettingController {

    @Resource
    private UserShopBindService userShopBindService;
    @Autowired
    private DataSource dataSource;

    // 获取店铺信息
    @GetMapping("/get")
    public Result get(@RequestParam Long userId) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM shop_setting WHERE shop_id=?");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("avatar", rs.getString("avatar"));
                map.put("name", rs.getString("name"));
                map.put("phone", rs.getString("phone"));
                map.put("address", rs.getString("address"));
                map.put("time", rs.getString("business_time"));
                map.put("desc", rs.getString("description"));
                map.put("startPrice", rs.getDouble("start_price"));
                map.put("fee", rs.getDouble("delivery_fee"));
                map.put("range", rs.getString("delivery_range"));
                map.put("autoAccept", rs.getInt("auto_accept"));
                return Result.success(map);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return Result.success(new HashMap<>());
    }

/**
 * 保存店铺设置信息的接口方法
 * @param data 包含店铺设置信息的Map集合
 * @return 返回操作结果，成功或失败
 */
    @PostMapping("/save")
    public Result save(@RequestBody Map<String, Object> data) {
        try {
        // 从请求数据中获取用户ID并转换为Long类型
            Long userId = Long.parseLong(data.get("userId").toString());
        // 根据用户ID获取其默认店铺ID
            Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();

            //处理 avatar，只存相对路径
            String avatar = str(data.get("avatar"));
            if (avatar.startsWith("http://localhost:8080")) {
                avatar = avatar.replace("http://localhost:8080", "");
            }

            try (Connection conn = dataSource.getConnection()) {
                String sqlSetting = "REPLACE INTO shop_setting(shop_id,name,phone,address,business_time,description," +
                        "start_price,delivery_fee,delivery_range,auto_accept,avatar) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement psSetting = conn.prepareStatement(sqlSetting);
                psSetting.setLong(1, shopId);
                psSetting.setString(2, str(data.get("name")));
                psSetting.setString(3, str(data.get("phone")));
                psSetting.setString(4, str(data.get("address")));
                psSetting.setString(5, str(data.get("time")));
                psSetting.setString(6, str(data.get("desc")));
                psSetting.setDouble(7, dbl(data.get("startPrice")));
                psSetting.setDouble(8, dbl(data.get("fee")));
                psSetting.setString(9, str(data.get("range")));

                String autoAcceptStr = data.get("autoAccept") == null ? "0" : data.get("autoAccept").toString();
                if ("undefined".equals(autoAcceptStr)) autoAcceptStr = "0";
                psSetting.setInt(10, Integer.parseInt(autoAcceptStr));

                psSetting.setString(11, avatar); // 这里存处理后的相对路径
                psSetting.executeUpdate();

                // 同步更新 shop 表的 logo
                String sqlShop = "UPDATE shop SET name = ?, logo = ? WHERE id = ?";
                PreparedStatement psShop = conn.prepareStatement(sqlShop);
                psShop.setString(1, str(data.get("name")));
                psShop.setString(2, avatar);
                psShop.setLong(3, shopId);
                psShop.executeUpdate();

                return Result.success();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("保存失败");
        }
    }

    // 安全转字符串
    private String str(Object o) {
        return o == null ? "" : o.toString();
    }

    // 安全转数字
    private double dbl(Object o) {
        if (o == null) return 0.0;
        try {
            return Double.parseDouble(o.toString());
        } catch (Exception e) {
            return 0.0;
        }
    }
}