package com.edu.uptc.handlingparking.controller;

import com.edu.uptc.handlingparking.enums.TypeVehicle;
import com.edu.uptc.handlingparking.model.*;
import com.edu.uptc.handlingparking.persistence.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingController {

    private HandlingPersistenceUser userPersistence;
    private HandlingPersistenceVehicleRate ratePersistence;
    private HandlingPersistenceVehicle vehiclePersistence;
    private HandlingPersistenceRecordParking recordPersistence;

    private List<User> users;
    private List<VehicleRate> rates;
    private List<Vehicle> vehicles;
    private List<RecordParking> records;

    private int maxCapacity;

    public ParkingController(int maxCapacity) {
        this.userPersistence = new HandlingPersistenceUser();
        this.ratePersistence = new HandlingPersistenceVehicleRate();
        this.vehiclePersistence = new HandlingPersistenceVehicle();
        this.recordPersistence = new HandlingPersistenceRecordParking();

        this.userPersistence.loadFile(com.edu.uptc.handlingparking.enums.ETypeFile.SER);
        this.ratePersistence.loadFile(com.edu.uptc.handlingparking.enums.ETypeFile.CSV);
        this.vehiclePersistence.loadFile(com.edu.uptc.handlingparking.enums.ETypeFile.XML);
        this.recordPersistence.loadFile(com.edu.uptc.handlingparking.enums.ETypeFile.JSON);

        this.users = userPersistence.getUsers();
        this.rates = ratePersistence.getRates();
        this.vehicles = vehiclePersistence.getVehicles();
        this.records = recordPersistence.getRecords();

        this.maxCapacity = maxCapacity;
    }

    // ==== LOGIN ====
    public boolean login(String username, String password) {
        return users.stream()
                .anyMatch(u -> u.getUserName().equals(username) && u.getPassword().equals(password));
    }

    // ==== VEHICLES CRUD ====
    public boolean addVehicle(Vehicle v) {
        if (findVehicle(v.getLicensePlate()) != null) return false;
        double price = getRateForType(v.getTypeVehicle());
        v.setPricePerHour(price);
        vehicles.add(v);
        vehiclePersistence.setVehicles(vehicles);
        vehiclePersistence.dumpFile(com.edu.uptc.handlingparking.enums.ETypeFile.XML);
        return true;
    }

    public boolean deleteVehicle(String plate) {
        boolean removed = vehicles.removeIf(v -> v.getLicensePlate().equals(plate));
        if (removed) {
            vehiclePersistence.setVehicles(vehicles);
            vehiclePersistence.dumpFile(com.edu.uptc.handlingparking.enums.ETypeFile.XML);
        }
        return removed;
    }

    public boolean updateVehicle(Vehicle updated) {
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getLicensePlate().equals(updated.getLicensePlate())) {
                updated.setPricePerHour(getRateForType(updated.getTypeVehicle()));
                vehicles.set(i, updated);
                vehiclePersistence.setVehicles(vehicles);
                vehiclePersistence.dumpFile(com.edu.uptc.handlingparking.enums.ETypeFile.XML);
                return true;
            }
        }
        return false;
    }

    public Vehicle findVehicle(String plate) {
        return vehicles.stream()
                .filter(v -> v.getLicensePlate().equals(plate))
                .findFirst()
                .orElse(null);
    }

    public List<Vehicle> listVehicles() {
        return new ArrayList<>(vehicles);
    }

    // ==== RECORDS (PARQUEO) ====
    public boolean parkVehicle(String plate, LocalDateTime entryTime) {
        if (getOccupied() >= maxCapacity) return false; // sin cupo
        Vehicle v = findVehicle(plate);
        if (v == null) return false;
        RecordParking r = new RecordParking(plate, entryTime, null, 0);
        records.add(r);
        recordPersistence.setRecords(records);
        recordPersistence.dumpFile(com.edu.uptc.handlingparking.enums.ETypeFile.JSON);
        return true;
    }

    public boolean departVehicle(String plate, LocalDateTime departureTime) {
        for (RecordParking r : records) {
            if (r.getLicensePlate().equals(plate) && r.getDepartureTime() == null) {
                Duration d = Duration.between(r.getEntryTime(), departureTime);
                long minutes = d.toMinutes();
                long hours = (minutes + 59) / 60; // redondeo hacia arriba
                Vehicle v = findVehicle(plate);
                double price = (v != null) ? v.getPricePerHour() : 0;
                r.setDepartureTime(departureTime);
                r.setTotal(price * hours);
                recordPersistence.setRecords(records);
                recordPersistence.dumpFile(com.edu.uptc.handlingparking.enums.ETypeFile.JSON);
                return true;
            }
        }
        return false;
    }

    public List<RecordParking> listRecords() {
        return new ArrayList<>(records);
    }

    // ==== REPORTES ====
    public long vehiclesEnteredOnDay(LocalDate date) {
        return records.stream()
                .filter(r -> r.getEntryTime().toLocalDate().equals(date))
                .count();
    }

    public double totalCollectedOnDay(LocalDate date) {
        return records.stream()
                .filter(r -> r.getDepartureTime() != null && r.getDepartureTime().toLocalDate().equals(date))
                .mapToDouble(RecordParking::getTotal)
                .sum();
    }

    // ==== HELPERS ====
    public int getMaxCapacity() { return maxCapacity; }

    public long getOccupied() {
        return records.stream().filter(r -> r.getDepartureTime() == null).count();
    }

    private double getRateForType(TypeVehicle type) {
        return rates.stream()
                .filter(r -> r.getTypeVehicle().equals(type))
                .mapToDouble(VehicleRate::getPrice)
                .findFirst()
                .orElse(0);
    }
}
