package org.example.service;
import org.example.entity.User;
public interface UserService {
    User login(String username, String password);
    void register(User user);
/**
 * 根据用户ID更新用户信息
 * 该方法会根据用户对象中的ID字段，更新数据库中对应的用户记录
 *
 * @param user 包含更新后用户信息的User对象，其中ID用于确定要更新的记录
 */
    void updateById(User user);
    String encodePassword(String password);
    boolean checkPassword(String rawPassword, String encodedPassword);
}