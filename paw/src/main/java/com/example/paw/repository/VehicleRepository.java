package com.example.paw.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.paw.model.Vehicle;

@Repository
public class VehicleRepository {

    private final ConcurrentHashMap<String, Vehicle> vehicles = new ConcurrentHashMap<>();

    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    public Optional<Vehicle> findById(String id) {
        return Optional.ofNullable(vehicles.get(id));
    }

    public Vehicle save(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    public void deleteById(String id) {
        vehicles.remove(id);
    }
}