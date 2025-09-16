package com.example.paw.model;

import java.time.OffsetDateTime; 
import java.util.UUID;

public class Invoice {
    private String id;
    private String reservationId;
    private double amount;
    private OffsetDateTime issueDate; 
    private String status;

    public Invoice() {
        this.id = UUID.randomUUID().toString();
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public OffsetDateTime getIssueDate() { 
        return issueDate;
    }

    public void setIssueDate(OffsetDateTime issueDate) { 
        this.issueDate = issueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}