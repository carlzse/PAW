package com.example.paw.repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.paw.model.Invoice;

@Repository
public class InvoiceRepository {

    private final ConcurrentHashMap<String, Invoice> invoices = new ConcurrentHashMap<>();

    public List<Invoice> findAll() {
        return new ArrayList<>(invoices.values());
    }

    public Optional<Invoice> findById(String id) {
        return Optional.ofNullable(invoices.get(id));
    }

    public Invoice save(Invoice invoice) {
        invoices.put(invoice.getId(), invoice);
        return invoice;
    }

    public void deleteById(String id) {
        invoices.remove(id);
    }
}
