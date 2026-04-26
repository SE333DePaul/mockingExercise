package org.example.practice7_drift;

public class Order {
    private double amount;
    private String userId;

    public Order(double amount, String userId) {
        this.amount = amount;
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public String getUserId() {
        return userId;
    }
}
