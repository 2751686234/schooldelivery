package org.example.controller;
import org.example.entity.User;
import org.example.service.UserService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User u = userService.login(user.getUsername(), user.getPassword());
        return u != null ? Result.success(u) : Result.error("账号或密码错误");
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.register(user);
        return Result.success();
    }

    // ==================== 只新增这一个方法，不改动任何原有代码 ====================
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        userService.updateById(user);
        return Result.success("修改成功");
    }

}