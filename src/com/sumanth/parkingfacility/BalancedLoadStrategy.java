package com.sumanth.parkingfacility;

import java.util.*;

public class BalancedLoadStrategy implements SpotAllocationStrategy{
    @Override
    public Optional<ParkingSpot> allocateSpot(List<Floor> floors, Vehicle vehicle) {
        Map<Floor, Long> availableSpotCountMap = new HashMap<>();
        for(Floor floor: floors)
        {
            availableSpotCountMap.put(floor,floor.getAvailableParkingSpotCount(vehicle));
        }

        floors.sort((a,b) ->
                Long.compare(availableSpotCountMap.get(b),availableSpotCountMap.get(a)));

        for(Floor floor: floors)
        {
            Optional<ParkingSpot> parkingSpot =  floor.tryPark(vehicle);
            if(parkingSpot.isPresent())
            {
                return parkingSpot;
            }
        }
        return Optional.empty();
    }
}
