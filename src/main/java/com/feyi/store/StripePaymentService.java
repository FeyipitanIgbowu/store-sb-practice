package com.feyi.store;

public class StripePaymentService implements PaymentService {

    public void processPayment(double amount){
        System.out.println("Processing payment of Stripe"+ amount);
    }
}
