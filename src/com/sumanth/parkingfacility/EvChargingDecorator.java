package lld.parkingfacility;

public class EvChargingDecorator implements PricingStrategy{
    private final PricingStrategy wrappedStrategy;

    EvChargingDecorator(PricingStrategy pricingStrategy)
    {
        this.wrappedStrategy = pricingStrategy;
    }

    @Override
    public double calculatePrice(Ticket ticket) {
        double basePrice = wrappedStrategy.calculatePrice(ticket);
        return ticket.getVehicle().isChargingUsed()?basePrice+100.0:basePrice;
    }
}
