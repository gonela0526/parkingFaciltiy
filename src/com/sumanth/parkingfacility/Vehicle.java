package com.sumanth.parkingfacility;

import java.util.List;

public abstract class Vehicle {
    private final String vehicleNumber;

    public Vehicle(String vehicleNumber)
    {
        this.vehicleNumber = vehicleNumber;
    }

    public boolean canFitIn(ParkingSpotType parkingSpotType)
    {
        List<ParkingSpotType> parkingSpotTypes = this.getAllowedSpotTypes();
        return parkingSpotTypes.contains(parkingSpotType);
    }

    public abstract List<ParkingSpotType> getAllowedSpotTypes();

    public abstract double getBaseFare();

    public boolean isChargingUsed(){
        return false;
    }

    public String getVehicleNumber() {
        return this.vehicleNumber;
    }
}
