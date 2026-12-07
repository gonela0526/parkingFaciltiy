package com.sumanth.parkingfacility;

import java.util.List;

public class EV extends Vehicle{
    private final boolean wantsCharging;
    public EV(String vehicleNumber, boolean wantsCharging) {
        super(vehicleNumber);
        this.wantsCharging = wantsCharging;
    }

    @Override
    public List<ParkingSpotType> getAllowedSpotTypes() {
        return List.of(ParkingSpotType.ELECTRIC);
    }

    @Override
    public double getBaseFare() {
        return 60.0;
    }

    @Override
    public boolean isChargingUsed()
    {
        return this.wantsCharging;
    }
}
