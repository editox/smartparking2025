package com.smartparking.smartparking.util;

import com.smartparking.smartparking.model.Vehicle;

import java.time.format.DateTimeFormatter;

public class TicketPrinter {

    public void printEntryTicket(Vehicle v) {
        System.out.println("========== ENTRY TICKET ==========");
        System.out.println("Plate: " + v.getPlate());
        System.out.println("Type: " + v.getType());
        System.out.println("Entry time: " + v.getEntryTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("==================================");
    }

    public void printExitTicket(Vehicle v, double payment) {
        System.out.println("========== EXIT TICKET ==========");
        System.out.println("Plate: " + v.getPlate());
        System.out.println("Type: " + v.getType());
        System.out.println("Exit time: " + v.getExitTime());
        System.out.println("Payment: $" + payment);
        System.out.println("=================================");
    }
}
