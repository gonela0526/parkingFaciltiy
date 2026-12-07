package com.sumanth.parkingfacility;

public class CashPaymentService implements PaymentStrategy{
    @Override
    public boolean pay(double amount) {
        System.out.println("Paid through the Cash Payment successfully with the amount: "+amount);
        return true;
    }
}
