package com.sumanth.parkingfacility;

public class FloorConfig {
    private final int compactCount;
    private final int largeCount;
    private final int electricCount;

    FloorConfig(int compactCount, int largeCount, int electricCount)
    {
        this.compactCount = compactCount;
        this.largeCount = largeCount;
        this.electricCount = electricCount;
    }

    public int getCompactCount()
    {
        return this.compactCount;
    }

    public int getLargeCount()
    {
        return this.largeCount;
    }

    public int getElectricCount()
    {
        return this.electricCount;
    }


}
