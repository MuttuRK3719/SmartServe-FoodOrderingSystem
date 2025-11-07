package com.foodapp;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepo orderRepo;
    public OrderEntity placeOrder(OrderEntity order) {
        order.setStatus("PENDING");
        return orderRepo.save(order);
    }
    public List<OrderEntity> getUserOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }
}
