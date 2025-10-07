package com.smartparking.smartparking.repository;

import com.smartparking.smartparking.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ParkingRepository {
    private List<Vehicle> vehicles = new ArrayList<>();
    private double totalEarnings = 0;

    public void add(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public Vehicle findByPlate(String plate) {
        return vehicles.stream()
                .filter(v -> v.getPlate().equalsIgnoreCase(plate) && v.getExitTime() == null)
                .findFirst().orElse(null);
    }

    public void updateEarnings(double amount) {
        totalEarnings += amount;
    }

    public List<Vehicle> findAll() {
        return vehicles;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }
}
