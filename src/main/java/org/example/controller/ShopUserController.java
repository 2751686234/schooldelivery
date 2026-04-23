package org.example.controller;

import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/shop/user")
public class ShopUserController {
    @Resource
    UserMapper userMapper;
    @Resource
    UserShopBindService userShopBindService;

    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "") String keyword
    ) {
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        List<User> list = userMapper.selectShopCustomerList(shopId, keyword);
        return Result.success(list);
    }
}