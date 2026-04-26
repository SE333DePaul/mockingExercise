package org.example.practice7_drift;


public class PaymentRequest {
    private double amount;
    private String currency;

    public PaymentRequest(double amount) {
        this.amount = amount;
//        this.currency = currency;
    }

    /*
        // NEW DRIFT - or you could also remove the entire constructor

        public PaymentRequest(double amount) {
        this.amount = amount;

     */

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}

