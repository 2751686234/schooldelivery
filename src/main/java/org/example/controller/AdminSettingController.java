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

@RestController
@RequestMapping("/admin/setting")
public class AdminSettingController {

    @Resource
    private UserMapper userMapper;

    // 你的项目就是这个加密器！！！
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/update-pwd")
    public Result updatePwd(@RequestBody Map<String, String> params) {
        Long id = Long.valueOf(params.get("id"));
        String oldPwd = params.get("oldPwd");
        String newPwd = params.get("newPwd");
        User user = userMapper.getById(id);
        if (!encoder.matches(oldPwd, user.getPassword())) {
            return Result.error("原密码错误");
        }
        String newPassword = encoder.encode(newPwd);
        userMapper.updatePwd(id, newPassword);

        LogUtil.log(id, user.getUsername(), "操作日志", "修改密码成功");

        return Result.success("修改成功");

    }
}