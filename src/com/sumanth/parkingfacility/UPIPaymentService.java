package lld.parkingfacility;

public class UPIPaymentService implements PaymentStrategy{

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid through the UPI Payment successfully with the amount: "+amount);
        return true;
    }
}
