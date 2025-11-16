package com.parkinglot.parkinglotSystem.parking;

import com.parkinglot.parkinglotSystem.vehical.Vehical;
import com.parkinglot.parkinglotSystem.vehical.VehicalSize;

public interface ParkingSpot {
    Long getParkingId();
    VehicalSize getSize();
    Boolean isAvailable();
    void vacate();
    void occupy(Vehical v);
}
