package com.sumanth.parkingfacility;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Floor {

    private final List<ParkingSpot> parkingSpots;
    private final int level;
    private final List<FloorObserver> observers = new ArrayList<>();

    Floor(int level, List<ParkingSpot> parkingSpots)
    {
        this.level = level;
        this.parkingSpots = parkingSpots;
    }

    public Optional<ParkingSpot> getFreeParkingSpot(Vehicle vehicle)
    {
        List<ParkingSpotType> allowedSpotTypes = vehicle.getAllowedSpotTypes();
        for(ParkingSpotType spotType: allowedSpotTypes)
        {
            Optional<ParkingSpot> returnedSpot =  this.parkingSpots.stream().filter(a->a.getParkingSpotType()==spotType && !a.isFilled())
                    .findFirst();

            if(returnedSpot.isPresent())
            {
                return returnedSpot;
            }
        }
        return Optional.empty();
    }

    public long getAvailableParkingSpotCount(Vehicle vehicle)
    {
        return parkingSpots
                .stream()
                .filter(a->!a.isFilled()&& vehicle.getAllowedSpotTypes().contains(a.getParkingSpotType()))
                .count();
    }

    public List<ParkingSpot> getParkingSpots()
    {
        return new ArrayList<>(this.parkingSpots);
    }

    public int getLevel()
    {
        return this.level;
    }

    public Map<ParkingSpotType,Long> displayBoard()
    {
        return parkingSpots.stream().filter(a->!a.isFilled())
                .collect(Collectors.groupingBy(ParkingSpot::getParkingSpotType,Collectors.counting()));
    }

    public void registerObserver(FloorObserver observer)
    {
        observers.add(observer);
    }

    private void notifyObservers()
    {
        for(FloorObserver observer: observers)
        {
            observer.onSpotStatusChanged(getLevel(),displayBoard());
        }
    }

    public void park(ParkingSpot spot,Vehicle vehicle)
    {
       spot.park(vehicle);
       notifyObservers();
    }

    public void vacate(ParkingSpot spot)
    {
        spot.vacate();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Floor{" +
                "parkingSpots=" + parkingSpots +
                ", level=" + level +
                '}';
    }

}
