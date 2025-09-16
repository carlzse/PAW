package com.example.paw.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.paw.model.Client;

@Repository
public class ClientRepository {

    private final ConcurrentHashMap<String, Client> clients = new ConcurrentHashMap<>();

    public List<Client> findAll() {
        return new ArrayList<>(clients.values());
    }

    public Optional<Client> findById(String id) {
        return Optional.ofNullable(clients.get(id));
    }

    public Client save(Client client) {
        clients.put(client.getId(), client);
        return client;
    }

    public void deleteById(String id) {
        clients.remove(id);
    }
}