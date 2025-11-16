package com.parkinglot.parkinglotSystem.ticket;

import com.parkinglot.parkinglotSystem.parking.ParkingSpot;
import com.parkinglot.parkinglotSystem.vehical.Vehical;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

@AllArgsConstructor
@Getter
@Setter
public class Ticket {

    private Long ticketId;
    private Vehical vehical;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public BigDecimal calculateParkingDuration() {
        return new BigDecimal(Duration.between(entryTime,
                Objects.requireNonNullElseGet(exitTime, LocalDateTime::now)).toMinutes());
    }

}
