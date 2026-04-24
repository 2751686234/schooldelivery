package org.example.controller;

import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 管理员用户控制器
 * 提供用户管理相关的API接口，包括用户列表查询、用户删除、状态更新和用户信息编辑等功能
 */
@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

    @Resource
    private UserMapper userMapper; // 用户数据访问层，用于与数据库进行交互

    // 用户列表 + 搜索
    @GetMapping("/list")
    public Result list(@RequestParam(required = false) String key) {
        List<User> list = userMapper.list();
        if (key != null && !key.trim().isEmpty()) {
            list = list.stream().filter(u ->
                    u.getUsername().contains(key) ||
                            u.getName().contains(key) ||
                            u.getPhone().contains(key)
            ).collect(Collectors.toList());
        }
        return Result.success(list);
    }

    // 真实删除
    @PostMapping("/delete")
    public Result delete(@RequestBody User user) {
        userMapper.deleteById(user.getId());
        return Result.success("删除成功");
    }

    // 启用 / 禁用
    @PostMapping("/updateStatus")
    public Result updateStatus(@RequestBody Map<String, Object> map) {
        Long id = Long.valueOf(map.get("id").toString());
        Integer status = Integer.valueOf(map.get("status").toString());
        userMapper.updateUserStatus(id, status);
        return Result.success();
    }
    // 保存编辑
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        userMapper.updateById(user);
        return Result.success();
    }
}