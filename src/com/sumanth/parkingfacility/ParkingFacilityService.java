package com.sumanth.parkingfacility;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.DoubleAdder;

public class ParkingFacilityService{

    private final ParkingFacility parkingFacility;
    private final PricingStrategy pricingStrategy;
    private final DoubleAdder totalRevenue = new DoubleAdder();

    ParkingFacilityService(ParkingFacility parkingFacility, PricingStrategy pricingStrategy)
    {
        this.parkingFacility = parkingFacility;
        this.pricingStrategy = pricingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime)
    {
        ParkingSpot parkingSpot = parkingFacility.getFreeSlot(vehicle);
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
            totalRevenue.add(fare);
            ticket.setFare(fare);
            ticket.markExit(exitTime);
            Floor floor = parkingFacility.getFloorByLevel(ticket.getParkingSpot().getFloorLevel());
            floor.vacate(ticket.getParkingSpot());
        }else{
            throw new PaymentFailedException("Payment is not completed");
        }


        System.out.println("For the Vehicle: "+ticket.getVehicle().getVehicleNumber()+" the fare is: "+fare);
    }

    public double getTotalRevenue()
    {
        return totalRevenue.sum();
    }


}
