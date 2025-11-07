package com.foodapp;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
    private final OrderRepo orderRepo;

    @PostMapping("/{orderId}")
    public String pay(@PathVariable Long orderId) {
        OrderEntity order = orderRepo.findById(orderId).orElseThrow();
        order.setStatus("PAID");
        orderRepo.save(order);
        return "Payment Successful!";
    }
}
