package org.example.practice7_drift;

public class Receipt {
    private boolean success;
    private String transactionId;

    public Receipt(boolean success, String transactionId) {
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
