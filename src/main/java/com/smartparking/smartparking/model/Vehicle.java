package com.smartparking.smartparking.model;

import java.time.LocalDateTime;

public class Vehicle {

    private String plate;
    private String type;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Vehicle(String plate, String type) {
        this.plate = plate;
        this.type = type;
        this.entryTime = LocalDateTime.now();
    }

    public String getPlate() { return plate; }
    public String getType() { return type; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }
}
