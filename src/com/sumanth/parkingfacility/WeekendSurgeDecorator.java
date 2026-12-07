package com.sumanth.parkingfacility;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class WeekendSurgeDecorator implements PricingStrategy{
    private final PricingStrategy wrappedStrategy;


    WeekendSurgeDecorator(PricingStrategy pricingStrategy)
    {
        this.wrappedStrategy = pricingStrategy;
    }

    @Override
    public double calculatePrice(Ticket ticket, LocalDateTime exitTime) {
        double basePrice = this.wrappedStrategy.calculatePrice(ticket, exitTime);
        return isWeekend(ticket)?basePrice*1.5:basePrice;
    }

    private boolean isWeekend(Ticket ticket)
    {
        return ticket.getEntryTime().getDayOfWeek().equals(DayOfWeek.SATURDAY) || ticket.getEntryTime().getDayOfWeek().equals(DayOfWeek.SUNDAY);
    }
}
