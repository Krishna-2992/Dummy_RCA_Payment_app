package com.example.dummyrca.controller;

import com.example.dummyrca.model.Payment;
import com.example.dummyrca.model.PaymentRequest;
import com.example.dummyrca.model.PaymentResponse;
import com.example.dummyrca.service.PaymentService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class PaymentController {
    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payments")
    public ResponseEntity<PaymentResponse> create(@RequestBody PaymentRequest req) {
        Payment p = paymentService.createPayment(req);
        return ResponseEntity.ok(new PaymentResponse(p.getId(), p.getStatus(), p.getCreatedAt()));
    }

    @GetMapping("/payments")
    public ResponseEntity<List<PaymentResponse>> list() {
        List<PaymentResponse> out = paymentService.listPayments().stream()
                .map(p -> new PaymentResponse(p.getId(), p.getStatus(), p.getCreatedAt()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(out);
    }

    @GetMapping("/payments/{id}")
    public ResponseEntity<Payment> get(@PathVariable String id) {
        UUID uuid = UUID.fromString(id);
        Payment p = paymentService.getPayment(uuid);
        return ResponseEntity.ok(p);
    }

    @GetMapping("/incidents/nullpointer")
    public ResponseEntity<String> causeNpe() {
        paymentService.simulateNullPointer();
        return ResponseEntity.ok("should not reach");
    }

    @GetMapping("/incidents/timeout")
    public ResponseEntity<String> causeTimeout() {
        paymentService.simulateTimeout();
        return ResponseEntity.ok("done");
    }
}
