package lld.parkingfacility;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ParkingFacility {
   private final List<Floor> floors;

   ParkingFacility(List<Floor> floors)
   {
       this.floors = floors;
   }

    public List<Floor> getFloors() {
        return new ArrayList<>(this.floors);
    }

    public ParkingSpot getFreeSlot(Vehicle vehicle)
    {

        List<Floor> floorList = this.getFloors();
        floorList.sort(Comparator.comparingInt(Floor::getLevel));

        for(Floor floor: floorList)
        {
            Optional<ParkingSpot> spot = floor.getFreeParkingSpot(vehicle);
            if(spot.isPresent())
            {
                return spot.get();
            }
        }

       throw new RuntimeException("No Parking slot found");
    }
}
