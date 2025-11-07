package com.foodapp;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public OrderEntity placeOrder(@RequestBody OrderEntity order) {
        return orderService.placeOrder(order);
    }

    @GetMapping("/{userId}")
    public List<OrderEntity> userOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }
}
