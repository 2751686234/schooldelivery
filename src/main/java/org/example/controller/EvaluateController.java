package org.example.controller;
import org.example.entity.Evaluate;
import org.example.mapper.EvaluateMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
@RestController
@RequestMapping("/evaluate")
public class EvaluateController {
    @Resource EvaluateMapper evaluateMapper;
    @PostMapping("/add") public Result add(@RequestBody Evaluate evaluate) { evaluateMapper.insert(evaluate); return Result.success(); }
    @GetMapping("/list") public Result list(Long shopId) { return Result.success(evaluateMapper.listByShopId(shopId)); }
}