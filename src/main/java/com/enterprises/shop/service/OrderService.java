package com.enterprises.shop.service;

import com.enterprises.shop.model.Order;
import com.enterprises.shop.model.OrderItem;
import com.enterprises.shop.model.Product;
import com.enterprises.shop.repository.OrderRepo;
import com.enterprises.shop.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;

    @Transactional
    public Order placeOrder(Order order) {
        // validate stock & adjust stock
        List<OrderItem> items = order.getItems();

        for (OrderItem it : items) {
            Product p = productRepo.findById(it.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + it.getProductId()));

            if (p.getStock() == null || p.getStock() < it.getQuantity()) {
                throw new RuntimeException("Insufficient stock for " + p.getName());
            }
            // reduce stock
            p.setStock(p.getStock() - it.getQuantity());
            productRepo.save(p);

            // ensure snapshot correctness: name & price
            it.setProductName(p.getName());
            it.setPrice(p.getPrice());
        }

        // compute total
        BigDecimal total = items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);;

        order.setTotal(total);
        order.setCreatedAt(java.time.LocalDateTime.now());
        order.setOrderNumber(generateOrderNumber());
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }
    private String generateOrderNumber() {
        long count = orderRepo.count() + 1;
        String date = java.time.LocalDate.now().toString().replace("-", "");
        return "ORD-" + date + "-" + String.format("%04d", count);
    }

}
