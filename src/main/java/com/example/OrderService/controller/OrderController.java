package com.example.OrderService.controller;

import com.example.OrderService.model.Order;
import com.example.OrderService.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAll();
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return service.save(order);
    }
}
