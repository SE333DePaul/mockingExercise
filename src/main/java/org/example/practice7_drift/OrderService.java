package org.example.practice7_drift;


public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }

    public Receipt processOrder(Order order) {
        PaymentRequest request = new PaymentRequest(order.getAmount());
//        PaymentRequest request = new PaymentRequest(); // replace it with this
        PaymentResponse response = paymentService.charge(request);
        return new Receipt(response.isSuccess(), response.getTransactionId());
    }
}

