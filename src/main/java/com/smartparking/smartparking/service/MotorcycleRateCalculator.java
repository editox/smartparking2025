package com.smartparking.smartparking.service;

import com.smartparking.smartparking.model.Vehicle;

import java.time.temporal.ChronoUnit;

public class MotorcycleRateCalculator implements RateCalculator{

    @Override
    public double calculate(Vehicle vehicle) {
        long hours = Math.max(1, ChronoUnit.HOURS.between(vehicle.getEntryTime(), vehicle.getExitTime()));
        return hours * 3.0;
    }
}
