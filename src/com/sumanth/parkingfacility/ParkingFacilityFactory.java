package com.sumanth.parkingfacility;

import java.util.ArrayList;
import java.util.List;

public class ParkingFacilityFactory {

    public static ParkingFacility createFacility()
    {
        List<Floor> floors = new ArrayList<>();

        floors.add(FloorFactory.createFloor(1,new FloorConfig(6,3,0)));
        floors.add(FloorFactory.createFloor(2,new FloorConfig(3,8,2)));
        floors.add(FloorFactory.createFloor(3,new FloorConfig(0,2,10)));

        return new ParkingFacility(floors,new BalancedLoadStrategy());
    }



}
