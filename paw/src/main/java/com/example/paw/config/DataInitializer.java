package com.example.paw.config;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.paw.model.Client;
import com.example.paw.model.Reservation;
import com.example.paw.model.User;
import com.example.paw.model.Vehicle;
import com.example.paw.repository.ClientRepository;
import com.example.paw.repository.ReservationRepository;
import com.example.paw.repository.UserRepository;
import com.example.paw.repository.VehicleRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VehicleRepository vehicleRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ReservationRepository reservationRepository;

    public DataInitializer(VehicleRepository vehicleRepository, ClientRepository clientRepository, UserRepository userRepository, PasswordEncoder passwordEncoder, ReservationRepository reservationRepository) {
        this.vehicleRepository = vehicleRepository;
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
       
        vehicleRepository.save(new Vehicle("Toyota", "Corolla", 2020, "dostępny"));
        vehicleRepository.save(new Vehicle("BMW", "X5", 2023, "dostępny"));
        vehicleRepository.save(new Vehicle("Mercedes", "C-Class", 2021, "wypożyczony"));

       
        clientRepository.save(new Client("Anna", "Nowak", "anna@example.com"));
        clientRepository.save(new Client("Jan", "Kowalski", "jan@example.com"));

      
        userRepository.save(new User("admin", passwordEncoder.encode("adminpass"), "ADMIN"));
        userRepository.save(new User("client1", passwordEncoder.encode("clientpass"), "CLIENT"));
        
       
        
        
       
        Reservation staticReservation = new Reservation();
        staticReservation.setClientId("45925269-c28e-4ae5-ae32-07ac681759b4"); 
        staticReservation.setVehicleId("21382019-95cf-49e2-8111-e47fe93ade61"); 
        staticReservation.setStartDate(LocalDate.of(2025, 8, 18));
        staticReservation.setEndDate(LocalDate.of(2025, 8, 25));
        staticReservation.setStatus("pending");

      
        reservationRepository.save(staticReservation);


    }
}