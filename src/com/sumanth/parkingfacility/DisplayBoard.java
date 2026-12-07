package com.sumanth.parkingfacility;

import java.util.Map;

public class DisplayBoard implements FloorObserver{
    @Override
    public void onSpotStatusChanged(int floorLevel, Map<ParkingSpotType, Long> availableCounts) {
        System.out.println("Logs from Dashboard start");
        System.out.println("For the Floor Level: "+floorLevel);

        for(ParkingSpotType spot :availableCounts.keySet())
        {
            System.out.println("The "+spot+" type has "+availableCounts.getOrDefault(spot,0L)+" spots");
        }

        System.out.println("Dashboard logs ended");
        System.out.println("********************");
    }
}
