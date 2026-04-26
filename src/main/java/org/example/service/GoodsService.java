package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.entity.Goods;
import java.util.List;

public interface GoodsService extends IService<Goods> {
    List<Goods> getGoodsByShopId(Long shopId);
    List<Goods> getGoodsByShopIdAndName(Long shopId, String name, String sortProp, String sortOrder);
    boolean checkGoodsShop(Long goodsId, Long shopId);
}