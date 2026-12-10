package com.sumanth.parkingfacility;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class Floor {

    private final List<ParkingSpot> parkingSpots;
    private final int level;
    private final List<FloorObserver> observers = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    Floor(int level, List<ParkingSpot> parkingSpots)
    {
        this.level = level;
        this.parkingSpots = parkingSpots;
    }


    public Optional<ParkingSpot> tryPark(Vehicle vehicle)
    {
        lock.lock();
        try {
            List<ParkingSpotType> allowedSpotTypes = vehicle.getAllowedSpotTypes();
            for(ParkingSpotType spotType: allowedSpotTypes)
            {
                Optional<ParkingSpot> returnedSpot =  this.parkingSpots.stream().filter(a->a.getParkingSpotType()==spotType && !a.isFilled())
                        .findFirst();

                if(returnedSpot.isPresent())
                {
                    returnedSpot.get().park(vehicle);
                    notifyObservers();
                    return  returnedSpot;
                }
            }
        }
        finally {
            lock.unlock();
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

    public void vacate(ParkingSpot spot)
    {
        lock.lock();
        try{
            spot.vacate();
            notifyObservers();
        }finally {
            lock.unlock();
        }

    }

    @Override
    public String toString() {
        return "Floor{" +
                "parkingSpots=" + parkingSpots +
                ", level=" + level +
                '}';
    }

}
