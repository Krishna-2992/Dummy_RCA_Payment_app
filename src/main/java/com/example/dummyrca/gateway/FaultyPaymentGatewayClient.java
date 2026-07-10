package com.example.dummyrca.gateway;

import com.example.dummyrca.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Faulty gateway simulating a misconfiguration: `gateway.timeout` is documented
 * in seconds but this client mistakenly treats the value as milliseconds.
 * That makes the effective timeout extremely small and causes frequent
 * TimeoutExceptions during normal processing.
 */
@Component
public class FaultyPaymentGatewayClient implements PaymentGatewayClient {
    private static final Logger log = LoggerFactory.getLogger(FaultyPaymentGatewayClient.class);

    // configured value is intended to be seconds but the client treats it as ms
    @Value("${gateway.timeout:2}")
    private int configuredTimeout;

    @Override
    public void process(Payment payment) throws TimeoutException {
        int timeoutInterpretedAsMs = configuredTimeout; // bug: should multiply by 1000

        int processingMs = ThreadLocalRandom.current().nextInt(200, 800);
        log.info("gateway.process id={} configured={} (interpreted ms) processing={}ms",
                payment.getId(), configuredTimeout, processingMs);

        try {
            Thread.sleep(processingMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("interrupted", e);
        }

        if (processingMs > timeoutInterpretedAsMs) {
            throw new TimeoutException("Gateway timed out after " + timeoutInterpretedAsMs + "ms (configured value interpreted as ms)");
        }
    }
}
