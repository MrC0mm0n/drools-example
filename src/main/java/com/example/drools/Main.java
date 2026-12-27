package com.example.drools;

import com.example.drools.model.CustomerTier;
import com.example.drools.model.Order;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        DiscountService discountService = new DiscountService();

        List<Order> sampleOrders = List.of(
                new Order("ORD-101", "Alice", CustomerTier.GOLD, 60.00),
                new Order("ORD-102", "Bob", CustomerTier.SILVER, 80.00),
                new Order("ORD-103", "Charlie", CustomerTier.REGULAR, 150.00),
                new Order("ORD-104", "Diana", CustomerTier.GOLD, 600.00),
                new Order("ORD-105", "Evan", CustomerTier.REGULAR, 40.00)
        );

        System.out.println("=== Step 1: discountKBase (discountKSession) ===");
        for (Order order : sampleOrders) {
            discountService.applyDiscountRules(order);
            System.out.println(order);
        }

        System.out.println();
        System.out.println("=== Step 2: shippingKBase (shippingKSession) ===");
        for (Order order : sampleOrders) {
            discountService.applyShippingRules(order);
            System.out.println(order);
        }
    }
}
