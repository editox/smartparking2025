package com.smartparking.smartparking.util;

import com.smartparking.smartparking.repository.ParkingRepository;

public class ReportPrinter {
    public String generateReport(ParkingRepository repo) {
        return String.format("Total vehicles: %d | Total earnings: $%.2f",
                repo.findAll().size(),
                repo.getTotalEarnings());
    }
}
