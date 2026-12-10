package com.sumanth.parkingfacility;

import java.util.*;

public class ParkingFacility {
   private final List<Floor> floors;
   private final SpotAllocationStrategy allocationStrategy;

   ParkingFacility(List<Floor> floors,SpotAllocationStrategy allocationStrategy)
   {
       this.floors = floors;
       this.allocationStrategy = allocationStrategy;
   }

    public List<Floor> getFloors() {
        return new ArrayList<>(this.floors);
    }

    public Floor getFloorByLevel(int floorLevel)
    {
       return  floors
                .stream()
                .filter(f -> f.getLevel() == floorLevel)
                .findFirst().orElseThrow(() ->new NoSuchElementException("Floor is not found with level: "+floorLevel));

    }

    public ParkingSpot getFreeSlot(Vehicle vehicle)
    {
        Optional<ParkingSpot> parkingSpot = allocationStrategy.allocateSpot(new ArrayList<>(floors),vehicle);

        if(parkingSpot.isPresent())
        {
            return parkingSpot.get();
        }

        throw new ParkingFullException("Parking is full and unable to find the free slot");
    }
}
