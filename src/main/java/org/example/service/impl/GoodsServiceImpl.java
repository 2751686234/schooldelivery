package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.entity.Goods;
import org.example.mapper.GoodsMapper;
import org.example.service.GoodsService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {

    @Override
    public List<Goods> getGoodsByShopId(Long shopId) {
        LambdaQueryWrapper<Goods> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Goods::getShopId, shopId);
        return list(wrapper);
    }

    @Override
    public List<Goods> getGoodsByShopIdAndName(Long shopId, String name, String sortProp, String sortOrder) {
        LambdaQueryWrapper<Goods> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Goods::getShopId, shopId);

        // 模糊搜索
        if (name != null && !name.trim().isEmpty()) {
            wrapper.like(Goods::getName, name.trim());
        }

        // 排序处理
        if (sortProp != null && sortOrder != null) {
            boolean isAsc = "ascending".equals(sortOrder);
            switch (sortProp) {
                case "id":
                    wrapper.orderBy(true, isAsc, Goods::getId);
                    break;
                case "name":
                    wrapper.orderBy(true, isAsc, Goods::getName);
                    break;
                case "price":
                    wrapper.orderBy(true, isAsc, Goods::getPrice);
                    break;
                case "status":
                    wrapper.orderBy(true, isAsc, Goods::getStatus);
                    break;
                default:
                    // 默认按ID倒序
                    wrapper.orderByDesc(Goods::getId);
                    break;
            }
        } else {
            // 无排序条件时，默认按ID倒序
            wrapper.orderByDesc(Goods::getId);
        }

        return list(wrapper);
    }

    @Override
    public boolean checkGoodsShop(Long goodsId, Long shopId) {
        Goods goods = getById(goodsId);
        return goods != null && shopId.equals(goods.getShopId());
    }
}