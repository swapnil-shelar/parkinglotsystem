package com.parkinglot.parkinglotSystem.fare;

import com.parkinglot.parkinglotSystem.ticket.Ticket;
import com.parkinglot.parkinglotSystem.vehical.VehicalSize;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PeakHoursFareStrategy implements FareStrategy{

    private final static BigDecimal PEAK_HOUR_FARE = new BigDecimal("1.5");

    @Override
    public BigDecimal calculateFare(Ticket t, BigDecimal inputFare) {
        BigDecimal fare = inputFare;

        if(isPeakHour(t.getEntryTime())){
            fare = fare.multiply(PEAK_HOUR_FARE);
        }
        return fare;
    }

    private boolean isPeakHour(LocalDateTime time){
        int hour = time.getHour();
        return ((hour >= 7 && hour <= 10) || (hour >= 19 && hour <= 22));
    }
}
