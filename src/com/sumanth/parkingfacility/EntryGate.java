package com.sumanth.parkingfacility;

import java.time.LocalDateTime;

public class EntryGate {
    private final String gateId;
    private final ParkingFacilityService service;


    EntryGate(String gateId, ParkingFacilityService service)
    {
        this.gateId = gateId;
        this.service = service;
    }

    public Ticket processEntry(Vehicle vehicle, LocalDateTime entryTime)
    {
        System.out.println("Vehicle is entering into the Gate :"+this.gateId+" in the thread "+Thread.currentThread().getName());
        return service.parkVehicle(vehicle,entryTime);
    }


}
