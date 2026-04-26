package org.example.controller;

import org.example.entity.Order;
import org.example.entity.Shop;
import org.example.mapper.OrderMapper;
import org.example.service.UserShopBindService;
import org.example.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商店财务控制器，提供商店财务相关的API接口
 */
@RestController
@RequestMapping("/shop/finance")
public class ShopFinanceController {

    @Resource
    private OrderMapper orderMapper; // 订单数据访问对象

    @Resource
    private UserShopBindService userShopBindService; // 用户店铺绑定服务

    /**
     * 获取商店财务概览数据
     * @param userId 用户ID
     * @return 返回包含今日和本月收入、订单数量的结果对象
     */
    @GetMapping("/overview")
    public Result overview(@RequestParam Long userId) {
        try {
            // 获取用户默认店铺
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();

            // 获取今天和本月的起止时间
            LocalDate today = LocalDate.now();
            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

            LocalDate firstDayOfMonth = today.withDayOfMonth(1);
            LocalDateTime startOfMonth = firstDayOfMonth.atStartOfDay();
            LocalDateTime now = LocalDateTime.now();

            // 查询今日和本月的收入、订单数量
            BigDecimal todayIncome = orderMapper.getIncomeByDate(shopId, startOfDay, endOfDay);
            BigDecimal monthIncome = orderMapper.getIncomeByDate(shopId, startOfMonth, now);
            Integer todayOrder = orderMapper.getOrderCountByDate(shopId, startOfDay, endOfDay);
            Integer monthOrder = orderMapper.getOrderCountByDate(shopId, startOfMonth, now);

            // 构建返回结果
            Map<String, Object> map = new HashMap<>();
            map.put("todayIncome", todayIncome == null ? 0 : todayIncome.doubleValue());
            map.put("monthIncome", monthIncome == null ? 0 : monthIncome.doubleValue());
            map.put("todayOrder", todayOrder == null ? 0 : todayOrder);
            map.put("monthOrder", monthOrder == null ? 0 : monthOrder);

            return Result.success(map);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取财务数据失败");
        }
    }

    /**
     * 获取商店财务明细列表
     * @param userId 用户ID
     * @param startDate 开始日期（可选）
     * @param endDate 结束日期（可选）
     * @return 返回财务明细列表
     */
    @GetMapping("/list")
    public Result list(
            @RequestParam Long userId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        try {
            // 获取用户默认店铺
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return Result.error("未绑定店铺");
            }
            Long shopId = shop.getId();
            List<Order> list;
            // 根据日期范围查询财务明细
            if (startDate != null && endDate != null) {
                list = orderMapper.getFinanceListByDate(shopId, startDate, endDate);
            } else {
                list = orderMapper.getFinanceListAll(shopId);
            }
            return Result.success(list);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取财务明细失败");
        }
    }

    // 导出Excel报表
    @GetMapping("/export")
    public void export(
            @RequestParam Long userId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            HttpServletResponse response
    ) {
        try {
            Shop shop = userShopBindService.getDefaultShopByMerchant(userId);
            if (shop == null) {
                return;
            }
            Long shopId = shop.getId();

            // 1. 获取要导出的订单数据
            List<Order> list;
            if (startDate != null && endDate != null) {
                list = orderMapper.getFinanceListByDate(shopId, startDate, endDate);
            } else {
                list = orderMapper.getFinanceListAll(shopId);
            }

            // 2. 设置CSV下载响应头
            response.setContentType("text/csv;charset=utf-8");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("商家财务报表_" + System.currentTimeMillis(), "UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".csv");

            // 3. 输出表头（带BOM解决中文乱码）
            StringBuilder sb = new StringBuilder();
            // UTF-8 BOM，解决Excel打开中文乱码问题
            sb.append("\uFEFF");
            sb.append("订单号,客户姓名,联系电话,订单金额,订单状态,下单时间\n");

            // 4. 遍历数据输出
            for (Order o : list) {
                String statusText = "";
                switch (o.getStatus()) {
                    case 1: statusText = "待接单"; break;
                    case 2: statusText = "已接单"; break;
                    case 3: statusText = "配送中"; break;
                    case 4: statusText = "已完成"; break;
                    case 5: statusText = "已取消"; break;
                    default: statusText = "未知";
                }

                String phone = o.getPhone() == null ? "" : "\"" + o.getPhone() + "\"";

                String createTime = "";
                if (o.getCreateTime() != null) {
                    createTime = o.getCreateTime().toString().replace("T", " ");
                }

                sb.append(o.getOrderNo() == null ? "" : o.getOrderNo()).append(",")
                        .append(o.getName() == null ? "" : o.getName()).append(",")
                        .append(phone).append(",")
                        .append(o.getTotalPrice() == null ? "0" : o.getTotalPrice()).append(",")
                        .append(statusText).append(",")
                        .append(createTime).append("\n");
            }

            // 5. 写出数据
            response.getWriter().write(sb.toString());
            response.getWriter().flush();
            response.getWriter().close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}