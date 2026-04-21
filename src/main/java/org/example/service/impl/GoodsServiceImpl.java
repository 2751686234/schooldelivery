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
    public boolean checkGoodsShop(Long goodsId, Long shopId) {
        Goods goods = getById(goodsId);
        return goods != null && shopId.equals(goods.getShopId());
    }
}