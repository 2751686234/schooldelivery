package org.example.controller;

import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.util.LogUtil;
import org.example.util.Result;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 管理员设置控制器
 * 处理管理员相关设置请求，如密码修改等
 */
@RestController
@RequestMapping("/admin/setting")
public class AdminSettingController {

    @Resource
    private UserMapper userMapper;  // 用户数据访问对象，用于数据库操作

    // 你的项目就是这个加密器！！！
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();  // BCrypt密码加密器，用于密码加密和验证

    /**
     * 修改密码接口
     * @param params 包含用户ID、原密码和新密码的Map集合
     * @return 返回操作结果，包含成功或失败信息
     */
    @PostMapping("/update-pwd")
    public Result updatePwd(@RequestBody Map<String, String> params) {
        Long id = Long.valueOf(params.get("id"));  // 从请求参数中获取用户ID
        String oldPwd = params.get("oldPwd");      // 从请求参数中获取原密码
        String newPwd = params.get("newPwd");      // 从请求参数中获取新密码
        User user = userMapper.getById(id);        // 根据ID查询用户信息
        // 验证原密码是否正确
        if (!encoder.matches(oldPwd, user.getPassword())) {
            return Result.error("原密码错误");  // 原密码错误则返回错误信息
        }
        String newPassword = encoder.encode(newPwd);  // 对新密码进行加密
        userMapper.updatePwd(id, newPassword);        // 更新用户密码

        // 记录操作日志
        LogUtil.log(id, user.getUsername(), "操作日志", "修改密码成功");

        return Result.success("修改成功");  // 返回成功信息

    }
}