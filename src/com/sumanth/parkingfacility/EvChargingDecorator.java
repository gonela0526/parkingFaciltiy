package com.sumanth.parkingfacility;

import java.time.LocalDateTime;

public class EvChargingDecorator implements PricingStrategy{
    private final PricingStrategy wrappedStrategy;

    EvChargingDecorator(PricingStrategy pricingStrategy)
    {
        this.wrappedStrategy = pricingStrategy;
    }

    @Override
    public double calculatePrice(Ticket ticket, LocalDateTime exitTime) {
        double basePrice = wrappedStrategy.calculatePrice(ticket,exitTime);
        return ticket.getVehicle().isChargingUsed()?basePrice+100.0:basePrice;
    }
}
