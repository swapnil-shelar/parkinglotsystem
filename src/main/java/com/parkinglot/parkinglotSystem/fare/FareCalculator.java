package com.parkinglot.parkinglotSystem.fare;

import com.parkinglot.parkinglotSystem.ticket.Ticket;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
public class FareCalculator {
    private List<FareStrategy> fareStrategies;


    public BigDecimal calculateFare(Ticket ticket){
        BigDecimal fare = BigDecimal.ZERO;
        for(FareStrategy fareStrategy: fareStrategies){
            fare = fareStrategy.calculateFare(ticket, fare);
        }
        return fare;
    }
}
