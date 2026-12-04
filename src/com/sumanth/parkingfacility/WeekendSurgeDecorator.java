package lld.parkingfacility;

import java.time.DayOfWeek;

public class WeekendSurgeDecorator implements PricingStrategy{
    private final PricingStrategy wrappedStrategy;


    WeekendSurgeDecorator(PricingStrategy pricingStrategy)
    {
        this.wrappedStrategy = pricingStrategy;
    }

    @Override
    public double calculatePrice(Ticket ticket) {
        double basePrice = this.wrappedStrategy.calculatePrice(ticket);
        return isWeekend(ticket)?basePrice*1.5:basePrice;
    }

    private boolean isWeekend(Ticket ticket)
    {
        return ticket.getEntryTime().getDayOfWeek().equals(DayOfWeek.SATURDAY) || ticket.getEntryTime().getDayOfWeek().equals(DayOfWeek.SUNDAY);
    }
}
