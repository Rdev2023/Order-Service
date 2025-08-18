package com.example.OrderService.client;

import lombok.Data;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private double price;
}
