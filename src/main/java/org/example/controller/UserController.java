package org.example.controller;
import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.service.UserService;
import org.example.util.LogUtil;
import org.example.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;

    @Resource
    UserMapper userMapper;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        // 1. 先检查用户是否存在
        User u = userMapper.getByUsername(user.getUsername());
        if (u == null) {
            return Result.error("账号或密码错误");
        }

        // 2. 检查用户是否被禁用
        if (u.getStatus() != null && u.getStatus() == 0) {
            return Result.error("该用户已被禁用，有问题请联系管理员");
        }

        // 3. 验证密码
        boolean pwdMatch = userService.checkPassword(user.getPassword(), u.getPassword());
        if (!pwdMatch) {
            return Result.error("账号或密码错误");
        }

        return Result.success(u);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.register(user);
        return Result.success();
    }

/**
 * 更新用户信息的接口方法
 * @PostMapping("/update") 表示这是一个POST请求，访问路径为/update
 * @param user 通过@RequestBody注解接收前端传来的JSON格式的用户对象
 * @return 返回一个Result对象，包含操作成功的信息
 */
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
    // 调用userService的updateById方法更新用户信息
        userService.updateById(user);
    // 返回操作成功的结果信息
        return Result.success("修改成功");
    }

    @PostMapping("/update-pwd")
    public Result updatePwd(@RequestBody Map<String, String> params) {
        try {
            Long id = Long.parseLong(params.get("id"));
            String oldPwd = params.get("oldPwd");
            String newPwd = params.get("newPwd");

            User user = userMapper.getById(id);
            if (user == null) {
                return Result.error("用户不存在");
            }

            //正确校验原密码（加密比较）
            boolean pwdMatch = userService.checkPassword(oldPwd, user.getPassword());
            if (!pwdMatch) {
                return Result.error("原密码不正确");
            }

            // 新密码加密存储
            String encodedNewPwd = userService.encodePassword(newPwd);
            userMapper.updatePwd(id, encodedNewPwd);
            LogUtil.log(id, user.getUsername(), "操作日志", "修改密码成功");
            return Result.success("密码修改成功");

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改失败");
        }
    }
}