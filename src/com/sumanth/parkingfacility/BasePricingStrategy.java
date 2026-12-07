package com.sumanth.parkingfacility;

import java.time.LocalDateTime;

public class BasePricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(Ticket ticket, LocalDateTime exitTime) {
        return ticket.getBilledHours(exitTime)*ticket.getVehicle().getBaseFare();
    }
}
