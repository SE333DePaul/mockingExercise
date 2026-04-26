package org.example.practice7_drift;

public class PaymentResponse {
    private boolean success;
    private String transactionId;

    public PaymentResponse(boolean success, String transactionId) {
        this.success = success;
        this.transactionId = transactionId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getTransactionId() {
        return transactionId;
    }
}
