package com.smartparking.smartparking.controller;

import com.smartparking.smartparking.service.ParkingSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    @Autowired
    private ParkingSystem parkingSystem;

    @PostMapping("/enter")
    public String enterVehicle(@RequestParam String plate, @RequestParam String type) {
        return parkingSystem.addVehicle(plate, type);
    }

    @PostMapping("/exit")
    public String exitVehicle(@RequestParam String plate) {
        return parkingSystem.removeVehicle(plate);
    }

    @GetMapping("/report")
    public String getReport() {
        return parkingSystem.printReport();
    }
}
