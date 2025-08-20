package com.example.OrderService.service;

import com.example.OrderService.client.ProductClient;
import com.example.OrderService.client.ProductResponse;
import com.example.OrderService.model.Order;
import com.example.OrderService.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final ProductClient productClient;

    public OrderService(OrderRepository repository, ProductClient productClient) {
        this.repository = repository;
        this.productClient = productClient;
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order save(Order order) {
        // Fetch product info before saving order
        ProductResponse product = productClient.getProductById(order.getProductId());
        System.out.println("Ordering product: " + product.getName() + " for $" + product.getPrice() + " quantity:" + order.getQuantity());
        return repository.save(order);
    }
}

