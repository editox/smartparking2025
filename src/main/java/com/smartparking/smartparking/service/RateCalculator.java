package com.smartparking.smartparking.service;

import com.smartparking.smartparking.model.Vehicle;

public interface RateCalculator {
    double calculate(Vehicle vehicle);
}
