package com.example.paw.model;

import java.time.LocalDate;
import java.util.UUID;

public class Reservation {
    private String id;
    private String vehicleId;
    private String clientId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; 

    public Reservation() {
        this.id = UUID.randomUUID().toString();
    }

    public Reservation(String vehicleId, String clientId, LocalDate startDate, LocalDate endDate, String status) {
        this();
        this.vehicleId = vehicleId;
        this.clientId = clientId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}