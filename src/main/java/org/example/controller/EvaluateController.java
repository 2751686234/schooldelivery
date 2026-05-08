package org.example.controller;

import org.example.entity.Evaluate;
import org.example.entity.EvaluateDiscussion;
import org.example.mapper.EvaluateDiscussionMapper;
import org.example.mapper.EvaluateMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/evaluate")
public class EvaluateController {

    @Resource
    EvaluateMapper evaluateMapper;

    @Resource
    EvaluateDiscussionMapper discussionMapper;

    // 添加评价（首次评价或追评）
    @PostMapping("/add")
    public Result add(@RequestBody Evaluate evaluate) {
        try {
            if (evaluate.getOrderId() == null || evaluate.getUserId() == null ||
                    evaluate.getShopId() == null || evaluate.getScore() == null) {
                return Result.error("参数错误");
            }

            int firstCount = evaluateMapper.countFirstEvaluate(evaluate.getOrderId(), evaluate.getUserId());

            if (firstCount > 0) {
                evaluate.setType(2);
            } else {
                evaluate.setType(1);
            }

            evaluateMapper.insert(evaluate);
            return Result.success("评价成功");
        } catch (Exception e) {
            return Result.error("评价失败：" + e.getMessage());
        }
    }

    // 查询店铺评价
    @GetMapping("/listWithDiscussion")
    public Result listWithDiscussion(Long shopId) {
        try {
            List<Evaluate> evalList = evaluateMapper.listByShopId(shopId);

            List<Map<String, Object>> result = new ArrayList<>();
            for (Evaluate ev : evalList) {
                Map<String, Object> item = new HashMap<>();
                item.put("evaluate", ev);
                List<EvaluateDiscussion> discussions = discussionMapper.listByEvaluateId(ev.getId());
                item.put("discussions", discussions);
                item.put("discussionCount", discussions.size());
                result.add(item);
            }

            return Result.success(result);
        } catch (Exception e) {
            return Result.error("查询评价失败");
        }
    }

    // 查询某个订单的所有评价
    @GetMapping("/order/list")
    public Result orderList(@RequestParam Long orderId, @RequestParam Long userId) {
        try {
            List<Evaluate> list = evaluateMapper.listByOrderAndUser(orderId, userId);
            list.sort((a, b) -> Integer.compare(a.getType(), b.getType()));
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询订单评价失败");
        }
    }

    //删除评价
    @PostMapping("/delete")
    public Result delete(@RequestBody Map<String, Object> data) {
        try {
            Long id = Long.valueOf(data.get("id").toString());
            Long userId = Long.valueOf(data.get("userId").toString());
            // 先删除该评价下的所有讨论
            // 由于没有级联删除，需要手动删除讨论
            // 我们直接删除评价（讨论表没做外键，需要单独删除）
            // 简单处理：先查评价，确认是本人的再删
            Evaluate ev = evaluateMapper.getById(id);
            if (ev == null) {
                return Result.error("评价不存在");
            }
            if (!ev.getUserId().equals(userId)) {
                return Result.error("只能删除自己的评价");
            }
            // 删除该评价下的所有讨论
            try {
                // 查询该评价的所有讨论ID
                List<EvaluateDiscussion> discussions = discussionMapper.listByEvaluateId(id);
                for (EvaluateDiscussion d : discussions) {
                    discussionMapper.deleteDiscussionById(d.getId(), userId);
                }
            } catch (Exception e) {
                // 忽略删除讨论的异常
            }

            evaluateMapper.deleteById(id, userId);
            return Result.success("删除成功");
        } catch (Exception e) {
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    // 添加讨论
    @PostMapping("/discussion/add")
    public Result addDiscussion(@RequestBody EvaluateDiscussion discussion) {
        try {
            if (discussion.getEvaluateId() == null || discussion.getUserId() == null ||
                    discussion.getShopId() == null || discussion.getContent() == null ||
                    discussion.getContent().trim().isEmpty()) {
                return Result.error("参数错误");
            }
            discussionMapper.insert(discussion);
            return Result.success("讨论成功");
        } catch (Exception e) {
            return Result.error("讨论失败：" + e.getMessage());
        }
    }

    //删除讨论
    @PostMapping("/discussion/delete")
    public Result deleteDiscussion(@RequestBody Map<String, Object> data) {
        try {
            Long id = Long.valueOf(data.get("id").toString());
            Long userId = Long.valueOf(data.get("userId").toString());

            discussionMapper.deleteDiscussionById(id, userId);
            return Result.success("删除成功");
        } catch (Exception e) {
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    // 查询某个评价的讨论
    @GetMapping("/discussion/list")
    public Result discussionList(@RequestParam Long evaluateId) {
        try {
            return Result.success(discussionMapper.listByEvaluateId(evaluateId));
        } catch (Exception e) {
            return Result.error("查询讨论失败");
        }
    }

    // 检查订单的评价数量
    @GetMapping("/check")
    public Result check(@RequestParam Long orderId, @RequestParam Long userId) {
        int count = evaluateMapper.countByOrderAndUser(orderId, userId);
        return Result.success(count);
    }
}