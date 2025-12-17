package com.feyi.store;

public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of Paypal : "+ amount);

    }
}
