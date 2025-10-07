package com.smartparking.smartparking.service;

import com.smartparking.smartparking.model.Vehicle;
import com.smartparking.smartparking.util.TicketPrinter;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class ParkingSystem {

    private List<Vehicle> vehicles = new ArrayList<>();
    private double totalEarnings = 0;
    private TicketPrinter ticketPrinter = new TicketPrinter();

    public String addVehicle(String plate, String type) {
        Vehicle v = new Vehicle(plate, type);
        vehicles.add(v);
        ticketPrinter.printEntryTicket(v);
        return "Vehicle " + plate + " registered successfully.";
    }

    public String removeVehicle(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlate().equalsIgnoreCase(plate) && v.getExitTime() == null) {
                v.setExitTime(LocalDateTime.now());
                long hours = ChronoUnit.HOURS.between(v.getEntryTime(), v.getExitTime());
                if (hours == 0) hours = 1;

                double rate;
                if (v.getType().equalsIgnoreCase("car")) {
                    rate = 5;
                } else if (v.getType().equalsIgnoreCase("motorcycle")) {
                    rate = 3;
                } else {
                    rate = 4;
                }
                double payment = rate * hours;
                totalEarnings += payment;
                ticketPrinter.printExitTicket(v, payment);
                return "Vehicle " + plate + " paid $" + payment;
            }
        }
        return "Vehicle not found or already exited.";
    }

    public String printReport() {
        return "Total vehicles: " + vehicles.size() + " | Total earnings: $" + totalEarnings;
    }
}
