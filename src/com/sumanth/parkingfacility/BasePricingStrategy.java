package lld.parkingfacility;

public class BasePricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(Ticket ticket) {
        return ticket.getBilledHours()*ticket.getVehicle().getBaseFare();
    }
}
