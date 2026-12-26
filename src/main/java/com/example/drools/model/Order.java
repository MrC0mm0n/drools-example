package com.example.drools.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final String orderId;
    private final String customerName;
    private final CustomerTier tier;
    private final double originalAmount;

    private double discountAmount;
    private double finalAmount;
    private boolean freeShipping;
    private final List<String> appliedRules = new ArrayList<>();

    public Order(String orderId, String customerName, CustomerTier tier, double originalAmount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tier = tier;
        this.originalAmount = originalAmount;
        this.discountAmount = 0.0;
        this.finalAmount = originalAmount;
        this.freeShipping = false;
    }

    public void addDiscount(double amount, String ruleName) {
        this.discountAmount += amount;
        this.finalAmount = Math.max(0.0, this.originalAmount - this.discountAmount);
        this.appliedRules.add(ruleName);
    }

    public void enableFreeShipping(String ruleName) {
        this.freeShipping = true;
        this.appliedRules.add(ruleName);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public CustomerTier getTier() {
        return tier;
    }

    public double getOriginalAmount() {
        return originalAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public boolean isFreeShipping() {
        return freeShipping;
    }

    public List<String> getAppliedRules() {
        return Collections.unmodifiableList(appliedRules);
    }

    @Override
    public String toString() {
        return String.format(
                "Order[%s | %s (%s)] Original: $%.2f | Discount: $%.2f | Final: $%.2f | Free Shipping: %s | Rules: %s",
                orderId,
                customerName,
                tier,
                originalAmount,
                discountAmount,
                finalAmount,
                freeShipping ? "YES" : "NO",
                appliedRules.isEmpty() ? "None" : appliedRules
        );
    }
}
