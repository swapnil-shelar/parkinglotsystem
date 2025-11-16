package com.parkinglot.parkinglotSystem.parking;

import com.parkinglot.parkinglotSystem.fare.FareCalculator;
import com.parkinglot.parkinglotSystem.ticket.Ticket;
import com.parkinglot.parkinglotSystem.vehical.Vehical;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
public class ParkingLot {
    private final ParkingManager parkingManager;
    private final FareCalculator fareCalculator;

    public Ticket entry(Vehical v){

        ParkingSpot ps = parkingManager.parkVehicle(v);
        if(ps != null){
            Ticket t = new Ticket(1L,v, ps,  LocalDateTime.now(),null);
            return t;
        }
        return null;
    }


    public BigDecimal exit(Ticket t){
        if(t == null || t.getExitTime() != null){
            throw new RuntimeException("Ticket not valid");
        }

        t.setExitTime(LocalDateTime.now());
        parkingManager.unparkVehicle(t.getVehical());
        return fareCalculator.calculateFare(t);
    }
}
