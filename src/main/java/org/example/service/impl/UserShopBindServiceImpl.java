package org.example.service.impl;

import org.example.entity.Shop;
import org.example.mapper.UserShopBindMapper;
import org.example.service.UserShopBindService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class UserShopBindServiceImpl implements UserShopBindService {

    @Resource
    private UserShopBindMapper userShopBindMapper;

    @Override
    public Shop getDefaultShopByMerchant(Long userId) {
        return userShopBindMapper.selectDefaultShopByUserId(userId);
    }

    @Override
    public boolean checkShopBelongToMerchant(Long userId, Long shopId) {
        return userShopBindMapper.checkShopBelongToMerchant(userId, shopId) > 0;
    }
}