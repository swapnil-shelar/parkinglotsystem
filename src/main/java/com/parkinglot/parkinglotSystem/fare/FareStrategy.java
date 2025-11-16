package com.parkinglot.parkinglotSystem.fare;

import com.parkinglot.parkinglotSystem.ticket.Ticket;

import java.math.BigDecimal;

public interface FareStrategy {
    BigDecimal calculateFare(Ticket t, BigDecimal inputFare);
}
