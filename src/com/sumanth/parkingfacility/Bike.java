package com.sumanth.parkingfacility;

import java.util.List;

public class Bike extends  Vehicle{

    Bike(String vehicleNumber)
    {
        super(vehicleNumber);
    }

    @Override
    public List<ParkingSpotType> getAllowedSpotTypes() {
        return List.of(ParkingSpotType.COMPACT,ParkingSpotType.LARGE);
    }

    @Override
    public double getBaseFare() {
        return 20.0;
    }
}
