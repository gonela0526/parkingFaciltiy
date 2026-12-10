package com.sumanth.parkingfacility;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LowestFloorFirstStrategy implements SpotAllocationStrategy{

    @Override
    public Optional<ParkingSpot> allocateSpot(List<Floor> floors, Vehicle vehicle) {
        floors.sort(Comparator.comparingInt(Floor::getLevel));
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
