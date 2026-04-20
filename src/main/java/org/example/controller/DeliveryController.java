package org.example.controller;
import org.example.entity.Delivery;
import org.example.mapper.DeliveryMapper;
import org.example.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    @Resource DeliveryMapper deliveryMapper;
    @PostMapping("/add") public Result add(@RequestBody Delivery delivery) { deliveryMapper.insert(delivery); return Result.success(); }
    @GetMapping("/list") public Result list(Long userId) { return Result.success(deliveryMapper.listByCourier(userId)); }
    @PostMapping("/update") public Result update(@RequestBody Delivery delivery) { deliveryMapper.updateLocation(delivery); return Result.success(); }
}