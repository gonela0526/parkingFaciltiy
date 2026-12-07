package com.sumanth.parkingfacility;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FloorFactory {

    public static Floor createFloor(int floorLevel, FloorConfig floorConfig)
    {
        Floor floor =  new Floor(floorLevel,addSpots(floorLevel,floorConfig));
        floor.registerObserver(new DisplayBoard());
        return floor;
    }


    public static List<ParkingSpot> addSpots(int floorLevel, FloorConfig floorConfig)
    {
        int compactCount = floorConfig.getCompactCount();
        int electricCount = floorConfig.getElectricCount();
        int largeCount = floorConfig.getLargeCount();

        List<ParkingSpot> parkingSpotList = new ArrayList<>();
        createParkingSpot(parkingSpotList,compactCount,ParkingSpotType.COMPACT,floorLevel);
        createParkingSpot(parkingSpotList,electricCount,ParkingSpotType.ELECTRIC,floorLevel);
        createParkingSpot(parkingSpotList,largeCount,ParkingSpotType.LARGE,floorLevel);
        return parkingSpotList;
    }

    public static void createParkingSpot(List<ParkingSpot> parkingSpotList,int count, ParkingSpotType parkingSpotType, int floorLevel)
    {
        for(int i=1;i<=count;i++)
        {
            String ID = "F-"+floorLevel+parkingSpotType+"-"+i;
            parkingSpotList.add(new ParkingSpot(ID,parkingSpotType,floorLevel));
        }
    }

}
