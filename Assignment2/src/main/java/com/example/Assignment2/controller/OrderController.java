package com.example.Assignment2.controller;

import com.example.Assignment2.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam Long cartId, @RequestParam Long userId) {

        return service.checkout(cartId, userId);
    }
}
