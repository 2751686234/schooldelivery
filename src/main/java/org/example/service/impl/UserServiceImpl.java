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
        // 检查用户是否被禁用
        if (user.getStatus() != null && user.getStatus() == 0) {
            return null;
        }
        return BCryptUtil.match(password, user.getPassword()) ? user : null;
    }

    @Override
    public void register(User user) {
        if (user.getPassword() != null) {
            user.setPassword(BCryptUtil.encode(user.getPassword()));
        }
        if (user.getRole() == null) {
            user.setRole(1);
        }
        userMapper.insert(user);
    }

    @Override
    public void updateById(User user) {
        userMapper.updateById(user);
    }

    @Override
    public String encodePassword(String password) {
        return BCryptUtil.encode(password);
    }

    @Override
    public boolean checkPassword(String rawPassword, String encodedPassword) {
        return BCryptUtil.match(rawPassword, encodedPassword);
    }
}