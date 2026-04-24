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

/**
 * 商户用户控制器
 * 处理与商户用户相关的HTTP请求
 */
@RestController
@RequestMapping("/shop/user")
public class ShopUserController {
    // 注入用户数据访问层
    @Resource
    UserMapper userMapper;
    // 注入用户店铺绑定服务
    @Resource
    UserShopBindService userShopBindService;

    /**
     * 获取店铺客户列表
     * @param userId 用户ID，用于查询用户所属的店铺
     * @param keyword 搜索关键词，用于筛选客户列表，可选参数，默认为空字符串
     * @return 返回客户列表数据
     */
    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "") String keyword
    ) {
        // 根据用户ID获取默认店铺ID
        Long shopId = userShopBindService.getDefaultShopByMerchant(userId).getId();
        // 查询指定店铺的客户列表
        List<User> list = userMapper.selectShopCustomerList(shopId, keyword);
        // 返回成功响应，包含客户列表数据
        return Result.success(list);
    }
}