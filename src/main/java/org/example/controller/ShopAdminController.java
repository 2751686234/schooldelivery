package org.example.controller;

import org.example.entity.Goods;
import org.example.entity.Shop;
import org.example.service.GoodsService;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
 * 商家商品管理控制器
 * 提供商品列表、新增、修改、删除和上下架等功能的API接口
 */
@RestController
@RequestMapping("/goods")
public class ShopAdminController {

    @Resource
    private GoodsService goodsService;

    @Resource
    private UserShopBindService userShopBindService;

    // ==============================
    /// 商品列表（支持模糊搜索）
    // ==============================
    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String sortProp,
            @RequestParam(required = false) String sortOrder
    ) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) return Result.error("未绑定店铺");

        List<Goods> list = goodsService.getGoodsByShopIdAndName(shop.getId(), name, sortProp, sortOrder);
        return Result.success(list);
    }

    // ==============================
    /// 新增商品（自动绑定商家店铺）
    // ==============================
    @PostMapping("/add")
    public Result add(@RequestBody Goods goods, @RequestParam Long userId) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) return Result.error("未绑定店铺");

        goods.setShopId(shop.getId());
        goodsService.save(goods);
        return Result.success();
    }

    // ==============================
    /// 修改商品（权限校验）
    // ==============================
    @PostMapping("/update")
    public Result update(@RequestBody Goods goods, @RequestParam Long userId) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) return Result.error("未绑定店铺");

        if (!goodsService.checkGoodsShop(goods.getId(), shop.getId())) {
            return Result.error("无权限修改此商品");
        }

        goodsService.updateById(goods);
        return Result.success();
    }

    // ==============================
    /// 删除商品
    // ==============================
    @GetMapping("/delete")
    public Result delete(@RequestParam Long id, @RequestParam Long userId) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) return Result.error("未绑定店铺");

        if (!goodsService.checkGoodsShop(id, shop.getId())) {
            return Result.error("无权限删除此商品");
        }

        goodsService.removeById(id);
        return Result.success();
    }

    // ==============================
    /// 上下架
    // ==============================
    @GetMapping("/status")
    public Result status(@RequestParam Long id, @RequestParam Long userId) {
        Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
        if (shop == null) return Result.error("未绑定店铺");

        if (!goodsService.checkGoodsShop(id, shop.getId())) {
            return Result.error("无权限操作此商品");
        }

        Goods goods = goodsService.getById(id);
        goods.setStatus(goods.getStatus() == 1 ? 0 : 1);
        goodsService.updateById(goods);
        return Result.success();
    }
}