package com.edu.uptc.handlingparking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecordParking {
	
    private String licensePlate;
    private LocalDateTime entryTime;
    private LocalDateTime departureTime;
    private double total;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public RecordParking(String licensePlate, LocalDateTime entryTime, LocalDateTime departureTime, double total) {
        this.licensePlate = licensePlate;
        this.entryTime = entryTime;
        this.departureTime = departureTime;
        this.total = total;
    }

    public RecordParking(String licensePlate, String entryTime, String departureTime, double total) {
        this.licensePlate = licensePlate;

        if (entryTime != null && !entryTime.equals("null")) {
            if (entryTime.length() == 13) { 
                entryTime += ":00";       
            }
            this.entryTime = LocalDateTime.parse(entryTime, FORMATTER);
        }

        if (departureTime != null && !departureTime.equals("null")) {
            if (departureTime.length() == 13) {
                departureTime += ":00";
            }
            this.departureTime = LocalDateTime.parse(departureTime, FORMATTER);
        }

        this.total = total;
    }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    @Override
    public String toString() {
        return "RecordParking{" +
                "licensePlate='" + licensePlate + '\'' +
                ", entryTime=" + (entryTime != null ? entryTime.format(FORMATTER) : "null") +
                ", departureTime=" + (departureTime != null ? departureTime.format(FORMATTER) : "null") +
                ", total=" + total +
                '}';
    }
}
