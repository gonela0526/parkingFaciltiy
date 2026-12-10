package com.sumanth.parkingfacility;

import java.util.List;
import java.util.Optional;

public interface SpotAllocationStrategy {
    Optional<ParkingSpot> allocateSpot(List<Floor> floors, Vehicle vehicle);
}
