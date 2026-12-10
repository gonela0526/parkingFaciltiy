package com.sumanth.parkingfacility;

import java.time.LocalDateTime;

public class ExitGate {
    private final String gateId;
    private final ParkingFacilityService service;

    public ExitGate(String gateId, ParkingFacilityService service) {
        this.gateId = gateId;
        this.service = service;
    }

    public void processExit(Ticket ticket, LocalDateTime exitTime, PaymentStrategy paymentStrategy) throws PaymentFailedException {
        System.out.println("Vehicle exiting in the Gate :"+gateId+" with the Thread: "+Thread.currentThread().getName());
        service.exitVehicle(ticket,exitTime,paymentStrategy);
    }
}
