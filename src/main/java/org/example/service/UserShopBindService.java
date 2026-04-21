package org.example.service;

import org.example.entity.Shop;
import java.util.List;

public interface UserShopBindService {
    Shop getDefaultShopByMerchant(Long userId);
    boolean checkShopBelongToMerchant(Long userId, Long shopId);
}