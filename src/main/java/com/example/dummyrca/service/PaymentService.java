package com.example.dummyrca.service;

import com.example.dummyrca.exception.PaymentNotFoundException;
import com.example.dummyrca.model.Payment;
import com.example.dummyrca.model.PaymentRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final Map<UUID, Payment> store = Collections.synchronizedMap(new LinkedHashMap<>());

    public Payment createPayment(PaymentRequest req) {
        UUID id = UUID.randomUUID();
        Payment p = new Payment(id, req.getAmount() == null ? BigDecimal.ZERO : req.getAmount(),
                req.getCurrency() == null ? "USD" : req.getCurrency(), "CREATED", Instant.now());
        store.put(id, p);
        log.info("payment.created id={} amount={} currency={}", id, p.getAmount(), p.getCurrency());
        return p;
    }

    public List<Payment> listPayments() {
        return new ArrayList<>(store.values());
    }

    public Payment getPayment(UUID id) {
        Payment p = store.get(id);
        if (p == null) throw new PaymentNotFoundException("Payment " + id + " not found");
        return p;
    }

    // method to intentionally cause a NullPointerException for RCA examples
    public void simulateNullPointer() {
        log.info("Simulating NullPointerException");
        String s = null;
        s.length();
    }

    // method to intentionally simulate a timeout-like long operation
    public void simulateTimeout() {
        log.info("Simulating long processing (5s)");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
