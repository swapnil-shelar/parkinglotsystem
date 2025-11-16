package com.parkinglot.parkinglotSystem.parking;

import com.parkinglot.parkinglotSystem.vehical.Vehical;
import com.parkinglot.parkinglotSystem.vehical.VehicalSize;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class ParkingManager {

    Map<VehicalSize, List<ParkingSpot>> availableParkingSpots;
    Map<Vehical, ParkingSpot> vehicleToParkingSpotMapping;

    public ParkingSpot findParkingSpotForVehicle(Vehical v){
        VehicalSize vs = v.getSize();
        List<ParkingSpot> parkingSpotList = availableParkingSpots.get(vs);
        for(ParkingSpot ps: parkingSpotList){
            if(ps.isAvailable()){
                return ps;
            }
        }
        return null;
    }

    public ParkingSpot parkVehicle(Vehical v){
        ParkingSpot ps = findParkingSpotForVehicle(v);

        if(ps != null){
            ps.occupy(v);
            vehicleToParkingSpotMapping.put(v, ps);
            availableParkingSpots.get(v.getSize()).remove(ps);
            return ps;
        }
        return null;
    }

    public void unparkVehicle(Vehical v){
        ParkingSpot ps = vehicleToParkingSpotMapping.remove(v);
        if(ps != null){
            ps.vacate();
            availableParkingSpots.get(v.getSize()).add(ps);
        }
    }
}
