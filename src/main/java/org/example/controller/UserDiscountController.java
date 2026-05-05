package org.example.controller;

import org.example.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/discount")
public class UserDiscountController {

    @Autowired
    private DataSource dataSource;

    // 获取店铺有效的满减活动
    @GetMapping("/list")
    public Result list(@RequestParam Long shopId) {
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM discount WHERE shop_id=? AND status=1 ORDER BY condition_price ASC");
            ps.setLong(1, shopId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getLong("id"));
                map.put("name", rs.getString("name"));
                map.put("condition", rs.getDouble("condition_price"));
                map.put("discount", rs.getDouble("discount"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Result.success(list);
    }
}