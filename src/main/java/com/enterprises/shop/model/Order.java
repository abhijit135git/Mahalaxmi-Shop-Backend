package com.enterprises.shop.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "orderNumber", unique = true, nullable = false)
    private String orderNumber;

    @Column(name = "customerName")
    private String customerName;

    @Column(name = "phoneNumber")
    private String phoneNumber;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "createdAt")
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(cascade = CascadeType.ALL)
    private List<OrderItem> items;
}
