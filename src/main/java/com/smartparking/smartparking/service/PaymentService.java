package com.smartparking.smartparking.service;

import com.smartparking.smartparking.model.Vehicle;
import com.smartparking.smartparking.repository.ParkingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {
    private final ParkingRepository repository;

    public PaymentService(ParkingRepository repository) {
        this.repository = repository;
    }

    public double processPayment(Vehicle vehicle, RateCalculator rateCalculator) {
        vehicle.setExitTime(LocalDateTime.now());
        double amount = rateCalculator.calculate(vehicle);
        repository.updateEarnings(amount);
        return amount;
    }
}
