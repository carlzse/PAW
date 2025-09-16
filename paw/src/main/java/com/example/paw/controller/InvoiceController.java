package com.example.paw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paw.model.Invoice;
import com.example.paw.service.BillingService;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final BillingService billingService;

    @Autowired
    public InvoiceController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping("/generate/{reservationId}")
    public ResponseEntity<Invoice> generateInvoice(@PathVariable String reservationId) {
        Invoice invoice = billingService.generateInvoice(reservationId);
        return ResponseEntity.ok(invoice);
    }

    @GetMapping("/{invoiceId}")
    public ResponseEntity<Invoice> getInvoice(@PathVariable String invoiceId) {
        Invoice invoice = billingService.getInvoice(invoiceId);
        return ResponseEntity.ok(invoice);
    }
}