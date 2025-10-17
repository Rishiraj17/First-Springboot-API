package com.rishi.store;

public class PaypalPaymentService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal");
        System.out.println("Amount="+amount);
    }
}
