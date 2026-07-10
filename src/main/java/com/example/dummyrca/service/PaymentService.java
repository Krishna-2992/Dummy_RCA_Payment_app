package com.example.dummyrca.service;

import com.example.dummyrca.exception.PaymentNotFoundException;
import com.example.dummyrca.gateway.PaymentGatewayClient;
import com.example.dummyrca.model.Payment;
import com.example.dummyrca.model.PaymentRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.TimeoutException;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final Map<UUID, Payment> store = Collections.synchronizedMap(new LinkedHashMap<>());
    private final PaymentGatewayClient gatewayClient;

    public PaymentService(PaymentGatewayClient gatewayClient) {
        this.gatewayClient = gatewayClient;
    }

    /**
     * Public create method that processes payment with external gateway. If the
     * gateway times out or fails, the payment status is updated accordingly.
     */
    public Payment createPayment(PaymentRequest req) {
        Payment p = createPaymentLocally(req);

        try {
            gatewayClient.process(p);
            p.setStatus("COMPLETED");
            log.info("payment.completed id={}", p.getId());
        } catch (TimeoutException te) {
            p.setStatus("TIMEOUT");
            log.warn("payment.gateway.timeout id={} reason={}", p.getId(), te.getMessage());
        } catch (Exception e) {
            p.setStatus("FAILED");
            log.error("payment.gateway.failure id={} reason={}", p.getId(), e.toString(), e);
        }

        // update store with final status
        store.put(p.getId(), p);
        return p;
    }

    /**
     * Create payment locally without calling gateway. Useful for startup seeding
     * and isolated tests where gateway calls should be avoided.
     */
    public Payment createPaymentLocally(PaymentRequest req) {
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
