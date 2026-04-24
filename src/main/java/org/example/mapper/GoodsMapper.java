package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.example.entity.Goods;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * GoodsMapper 接口，继承 BaseMapper<Goods>
 * 用于处理商品相关的数据库操作
 */
@Mapper
public interface GoodsMapper extends BaseMapper<Goods> {

    // 【管理员】商品销量 TOP10
    @Select("SELECT " +
            "g.id, " +
            "g.name, " +
            "g.price, " +
            "IFNULL(SUM(oi.num), 0) AS sales, " +
            "IFNULL(SUM(oi.subtotal), 0) AS income " +
            "FROM goods g " +
            "LEFT JOIN order_item oi ON oi.goods_id = g.id " +
            "LEFT JOIN `order` o ON oi.order_id = o.id AND o.status = 4 " +  // 只算已完成订单
            "GROUP BY g.id " +
            "ORDER BY sales DESC " +
            "LIMIT 10")
    List<Map<String, Object>> adminGoodsTop10();
}