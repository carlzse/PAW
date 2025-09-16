package com.example.paw.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.paw.model.Invoice;

@Service
public class BillingService {

    private final RestTemplate restTemplate;
    private final String goBillingServiceUrl = "http://localhost:8081";

    public BillingService() {
        this.restTemplate = new RestTemplate();
    }

    public Invoice generateInvoice(String reservationId) {
        String url = goBillingServiceUrl + "/invoices/generate/" + reservationId;
        return restTemplate.postForObject(url, null, Invoice.class);
    }

    public Invoice getInvoice(String invoiceId) {
        String url = goBillingServiceUrl + "/invoices/" + invoiceId;
        return restTemplate.getForObject(url, Invoice.class);
    }
}