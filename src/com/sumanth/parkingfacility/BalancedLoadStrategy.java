package com.sumanth.parkingfacility;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class BalancedLoadStrategy implements SpotAllocationStrategy{
    @Override
    public Optional<ParkingSpot> findSpot(List<Floor> floors, Vehicle vehicle) {
        floors.sort((a,b) ->
                Long.compare(b.getAvailableParkingSpotCount(vehicle),a.getAvailableParkingSpotCount(vehicle)));
        for(Floor floor: floors)
        {
            Optional<ParkingSpot> parkingSpot =  floor.getFreeParkingSpot(vehicle);
            if(parkingSpot.isPresent())
            {
                return parkingSpot;
            }
        }
        return Optional.empty();
    }
}
