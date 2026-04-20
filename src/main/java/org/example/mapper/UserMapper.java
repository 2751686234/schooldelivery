package org.example.mapper;

import org.example.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

public interface UserMapper {
    @Select("select * from user where username=#{username}")
    User getByUsername(String username);

    // 完整字段，防止数据库非空报错
    @Insert("insert into user(username,password,name,phone,address,role,create_time) " +
            "values(#{username},#{password},#{name},#{phone},#{address},#{role},now())")
    int insert(User user);

    @Select("select * from user")
    List<User> list();

    // ==================== 只新增这一段 ====================
    @Update("update user set name=#{name}, phone=#{phone}, address=#{address} where id=#{id}")
    void updateById(User user);
}