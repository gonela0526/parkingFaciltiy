package lld.parkingfacility;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingFacilityService{

    private final ParkingFacility parkingFacility;
    private final PricingStrategy pricingStrategy;

    ParkingFacilityService(ParkingFacility parkingFacility, PricingStrategy pricingStrategy)
    {
        this.parkingFacility = parkingFacility;
        this.pricingStrategy = pricingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime)
    {
        ParkingSpot parkingSpot = parkingFacility.getFreeSlot(vehicle);
        parkingSpot.park(vehicle);
        return new Ticket(vehicle,parkingSpot,entryTime);
    }

    public void exitVehicle(Ticket ticket, LocalDateTime exitTime, PaymentStrategy paymentStrategy)
    {
        ticket.markExit(exitTime);
        double fare = pricingStrategy.calculatePrice(ticket);
        paymentStrategy.pay(fare);
        ticket.getParkingSpot().vacate();

        System.out.println("For the Vehicle: "+ticket.getVehicle().getVehicleNumber()+" the fare is: "+fare);
    }


}
