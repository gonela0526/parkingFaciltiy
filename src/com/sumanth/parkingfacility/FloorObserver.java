package com.sumanth.parkingfacility;

import java.util.Map;

public interface FloorObserver {
    void onSpotStatusChanged(int floorLevel,Map<ParkingSpotType,Long> availableCounts );
}
