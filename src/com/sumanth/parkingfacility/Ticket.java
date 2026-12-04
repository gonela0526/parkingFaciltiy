package lld.parkingfacility;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {

    private final Vehicle vehicle;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private final ParkingSpot parkingSpot;
    private double fare;

    Ticket(Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime)
    {
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        this.parkingSpot = parkingSpot;
        System.out.println("Ticket created successfully with Vehicle ID: "+ vehicle.getVehicleNumber()+
                " in the parking spot  "+parkingSpot.toString()+ " at the entry time: "+entryTime.toString());
    }

    public void markExit( LocalDateTime exitTime)
    {
        if(this.exitTime != null)
        {
            throw new IllegalStateException("Ticket is already expired");
        }
        if(exitTime.isBefore(this.entryTime))
        {
            throw new IllegalStateException("Exit Time should not before the entry time");
        }
        this.exitTime = exitTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public int getBilledHours(){
        if(this.exitTime == null)
        {
            throw new IllegalStateException("Vehicle didn't exited and cannot calculate the Bille dHours");
        }
        Duration duration = Duration.between(this.getEntryTime(),this.getExitTime());

        long seconds = duration.getSeconds();
        seconds += 3599;
        return Math.max(1,(int)(seconds/3600));
    }

    public ParkingSpot getParkingSpot(){
        return this.parkingSpot;
    }

    public void setFare(double fare)
    {
        this.fare = fare;
    }

    public double getFare()
    {
        return this.fare;
    }
}
