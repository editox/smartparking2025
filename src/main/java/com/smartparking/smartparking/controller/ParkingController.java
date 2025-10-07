package com.smartparking.smartparking.controller;

import com.smartparking.smartparking.repository.ParkingRepository;
import com.smartparking.smartparking.service.ParkingService;
import com.smartparking.smartparking.service.ParkingSystem;
import com.smartparking.smartparking.util.ReportPrinter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;
    private final ReportPrinter reportPrinter;
    private final ParkingRepository repository;

    public ParkingController(ParkingService parkingService, ReportPrinter reportPrinter, ParkingRepository repository) {
        this.parkingService = parkingService;
        this.reportPrinter = reportPrinter;
        this.repository = repository;
    }

    @PostMapping("/enter")
    public String enterVehicle(@RequestParam String plate, @RequestParam String type) {
        return parkingService.registerVehicle(plate, type);
    }

    @PostMapping("/exit")
    public String exitVehicle(@RequestParam String plate) {
        return parkingService.exitVehicle(plate);
    }

    @GetMapping("/report")
    public String report() {
        return reportPrinter.generateReport(repository);
    }
}
