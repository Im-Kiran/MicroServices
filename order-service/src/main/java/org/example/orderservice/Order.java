package org.example.orderservice;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="orders")

public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String productName;
    private Long userId;

}
