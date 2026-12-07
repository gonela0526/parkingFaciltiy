package com.sumanth.parkingfacility;

public class CardPaymentService implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Paid through the Card Payment successfully with the amount: "+amount);
        return true;
    }
}
