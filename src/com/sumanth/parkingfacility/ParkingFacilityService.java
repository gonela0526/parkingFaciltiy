package com.sumanth.parkingfacility;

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
        Floor floor = parkingFacility.getFloorByLevel(parkingSpot.getFloorLevel());
        floor.park(parkingSpot,vehicle);
        Ticket ticket = new Ticket(vehicle,parkingSpot,entryTime);

        System.out.println("Ticket created successfully with Vehicle ID: "+ vehicle.getVehicleNumber()+
                " in the parking spot  "+ parkingSpot + " at the entry time: "+entryTime.toString());

        return ticket;
    }

    public void exitVehicle(Ticket ticket, LocalDateTime exitTime, PaymentStrategy paymentStrategy) throws PaymentFailedException {

        double fare = pricingStrategy.calculatePrice(ticket,exitTime);
        boolean isPaid = paymentStrategy.pay(fare);
        if(isPaid)
        {
            ticket.setFare(fare);
            ticket.markExit(exitTime);
            Floor floor = parkingFacility.getFloorByLevel(ticket.getParkingSpot().getFloorLevel());
            floor.vacate(ticket.getParkingSpot());
        }else{
            throw new PaymentFailedException("Payment is not completed");
        }


        System.out.println("For the Vehicle: "+ticket.getVehicle().getVehicleNumber()+" the fare is: "+fare);
    }


}
