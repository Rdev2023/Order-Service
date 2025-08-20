package com.example.OrderService.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "orders_table")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;   // reference to Product in ProductService
    private int quantity;
}
