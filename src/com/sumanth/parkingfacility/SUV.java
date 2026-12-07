package com.sumanth.parkingfacility;

import java.util.List;

public class SUV extends Vehicle{
    SUV(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public List<ParkingSpotType> getAllowedSpotTypes() {
        return List.of(ParkingSpotType.LARGE);
    }

    @Override
    public double getBaseFare() {
        return 50.0;
    }
}
