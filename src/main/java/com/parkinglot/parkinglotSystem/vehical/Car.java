package com.parkinglot.parkinglotSystem.vehical;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Car implements Vehical{

    private String licencePlate;

    @Override
    public String getLicencePlate() {
        return this.licencePlate;
    }

    @Override
    public VehicalSize getSize() {
        return VehicalSize.MEDIUM;
    }
}
