package com.parkinglot.parkinglotSystem.fare;

import com.parkinglot.parkinglotSystem.ticket.Ticket;
import com.parkinglot.parkinglotSystem.vehical.VehicalSize;

import java.math.BigDecimal;

public class BaseFareStrategy implements FareStrategy{

    private static final BigDecimal SMALL_VEHICLE_RATE = new BigDecimal("1.0");
    private static final BigDecimal MEDIUM_VEHICLE_RATE = new BigDecimal("2.0");
    private static final BigDecimal LARGE_VEHICLE_RATE = new BigDecimal("3.0");

    @Override
    public BigDecimal calculateFare(Ticket t, BigDecimal inputFare) {
        BigDecimal fare = inputFare;
        BigDecimal rate = switch (t.getVehical().getSize()) {
            case VehicalSize.SMALL -> SMALL_VEHICLE_RATE;
            case VehicalSize.MEDIUM -> MEDIUM_VEHICLE_RATE;
            case VehicalSize.LARGE -> LARGE_VEHICLE_RATE;
        };
        fare = fare.add(rate.multiply(t.calculateParkingDuration()));
        return fare;
    }
}
