package com.parkinglot.parkinglotSystem.parking;

import com.parkinglot.parkinglotSystem.vehical.Vehical;
import com.parkinglot.parkinglotSystem.vehical.VehicalSize;

public class SmallParking implements ParkingSpot{

    private final Long parkingId;
    private Vehical vehical; // The vehicle currently occupying the spot.

    SmallParking(Long parkingId){
        this.parkingId = parkingId;
        vehical = null; // Parking spot available at initial.
    }

    @Override
    public Long getParkingId() {
        return this.parkingId;
    }

    @Override
    public VehicalSize getSize() {
        return VehicalSize.SMALL;
    }

    @Override
    public Boolean isAvailable() {
        return vehical == null;
    }

    @Override
    public void vacate() {
        this.vehical = null;
    }

    @Override
    public void occupy(Vehical v) {
        if(isAvailable())
            this.vehical = v;
        else{
            throw new RuntimeException("Parking spot is not available");
        }
    }
}
