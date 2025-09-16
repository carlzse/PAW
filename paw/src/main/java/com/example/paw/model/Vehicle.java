package com.example.paw.model;

import java.util.UUID;

public class Vehicle {
    private String id;
    private String brand;
    private String model;
    private int productionYear;
    private String status; 

    public Vehicle() {
        this.id = UUID.randomUUID().toString(); 
    }

    public Vehicle(String brand, String model, int productionYear, String status) {
        this(); 
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
        this.status = status;
    }

    // Gettery i Settery
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
               "id='" + id + '\'' +
               ", brand='" + brand + '\'' +
               ", model='" + model + '\'' +
               ", productionYear=" + productionYear +
               ", status='" + status + '\'' +
               '}';
    }
}