package com.smartparking.smartparking.service;

import com.smartparking.smartparking.model.Vehicle;
import com.smartparking.smartparking.repository.ParkingRepository;
import org.springframework.stereotype.Service;

@Service
public class ParkingService {

    private final ParkingRepository repository;
    private final PaymentService paymentService;

    public ParkingService(ParkingRepository repository, PaymentService paymentService) {
        this.repository = repository;
        this.paymentService = paymentService;
    }

    public String registerVehicle(String plate, String type) {
        Vehicle vehicle = new Vehicle(plate, type);
        repository.add(vehicle);
        return "Vehicle " + plate + " entered at " + vehicle.getEntryTime();
    }

    public String exitVehicle(String plate) {
        Vehicle vehicle = repository.findByPlate(plate);
        if (vehicle == null) {
            return "Vehicle not found or already exited.";
        }

        RateCalculator calculator = switch (vehicle.getType().toLowerCase()) {
            case "car" -> new CarRateCalculator();
            case "motorcycle" -> new MotorcycleRateCalculator();
            default -> new CarRateCalculator(); // Default
        };

        double payment = paymentService.processPayment(vehicle, calculator);
        return "Vehicle " + plate + " paid $" + payment;
    }
}
