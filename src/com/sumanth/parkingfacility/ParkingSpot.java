package com.sumanth.parkingfacility;

public class ParkingSpot {
   private final ParkingSpotType parkingSpotType;
   private volatile boolean isFilled;
   private final String ID;
   private Vehicle vehicle;
   private final int floorLevel;


   ParkingSpot(String ID,ParkingSpotType parkingSpotType,int floorLevel)
   {
       this.parkingSpotType = parkingSpotType;
       this.isFilled = false;
       this.ID = ID;
       this.vehicle = null;
       this.floorLevel = floorLevel;
   }

   public void park(Vehicle vehicle)
   {
       if(this.isFilled())
       {
           throw new IllegalStateException("The spot is already filled");
       }

       if(!vehicle.canFitIn(this.parkingSpotType))
       {
           throw new IllegalStateException("The Vehicle can not be fit into the Spot");
       }
       this.isFilled = true;
       this.vehicle = vehicle;
   }

   public void vacate()
   {
       this.isFilled = false;
       this.vehicle = null;
   }

    public boolean isFilled() {
        return isFilled;
    }

    public String getID()
    {
        return this.ID;
    }

    public int getFloorLevel()
    {
        return this.floorLevel;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "parkingSpotType=" + parkingSpotType +
                ", isFilled=" + isFilled +
                ", ID='" + ID + '\'' +
                ", vehicle=" + vehicle +
                '}';
    }
}
