package com.example.OrderService.service;

import com.example.OrderService.model.Order;
import com.example.OrderService.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order save(Order order) {
        return repository.save(order);
    }
}

