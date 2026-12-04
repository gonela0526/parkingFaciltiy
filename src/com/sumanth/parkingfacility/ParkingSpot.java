package lld.parkingfacility;

public class ParkingSpot {
   private final ParkingSpotType parkingSpotType;
   private boolean isFilled;
   private final String ID;
   private Vehicle vehicle;


   ParkingSpot(String ID,ParkingSpotType parkingSpotType)
   {
       this.parkingSpotType = parkingSpotType;
       this.isFilled = false;
       this.ID = ID;
       this.vehicle = null;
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
