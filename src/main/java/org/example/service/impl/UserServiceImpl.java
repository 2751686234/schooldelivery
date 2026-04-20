package org.example.service.impl;

import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.service.UserService;
import org.example.util.BCryptUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        User user = userMapper.getByUsername(username);
        if (user == null) return null;
        // 匹配明文密码 + 加密密码
        return BCryptUtil.match(password, user.getPassword()) ? user : null;
    }

    @Override
    public void register(User user) {
        // 密码加密
        if (user.getPassword() != null) {
            user.setPassword(BCryptUtil.encode(user.getPassword()));
        }
        // 默认角色：学生
        if (user.getRole() == null) {
            user.setRole(1);
        }
        userMapper.insert(user);
    }

    // ==================== 只新增这一段，不碰你原有代码 ====================
    @Override
    public void updateById(User user) {
        userMapper.updateById(user);
    }
}