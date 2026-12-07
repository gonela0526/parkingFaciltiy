package com.sumanth.parkingfacility;

import java.time.LocalDateTime;


public class Main {
    static void main() {

        Main main1 = new Main();
        try{
            main1.func();
        }catch (PaymentFailedException e)
        {
            System.out.println(e.getMessage());
        }

    }

    public void func() throws PaymentFailedException
    {
        ParkingFacility pf = ParkingFacilityFactory.createFacility();

        PricingStrategy pricing = new EvChargingDecorator(
                new WeekendSurgeDecorator(
                        new BasePricingStrategy()
                ));

        ParkingFacilityService service = new ParkingFacilityService(pf,pricing);

        Vehicle v1 = new Bike("ID124");
        Ticket ticket = service.parkVehicle(v1,LocalDateTime.now().minusHours(5));
        PaymentStrategy payment = new CardPaymentService();


        Vehicle v2 = new EV("ID125",true);
        Ticket ticket2 = service.parkVehicle(v2,LocalDateTime.now().minusHours(4));
        PaymentStrategy payment2 = new CashPaymentService();


        service.exitVehicle(ticket,LocalDateTime.now().plusHours(2),payment);
        service.exitVehicle(ticket2,LocalDateTime.now().plusHours(1),payment2);


    }
}
