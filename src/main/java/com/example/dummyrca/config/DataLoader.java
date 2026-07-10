package com.example.dummyrca.config;

import com.example.dummyrca.model.PaymentRequest;
import com.example.dummyrca.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {
    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Bean
    CommandLineRunner seed(PaymentService paymentService) {
        return args -> {
            log.info("Seeding sample payments (local only, gateway NOT called)");
            PaymentRequest r1 = new PaymentRequest();
            r1.setAmount(new BigDecimal("12.34"));
            r1.setCurrency("USD");
            paymentService.createPaymentLocally(r1);

            PaymentRequest r2 = new PaymentRequest();
            r2.setAmount(new BigDecimal("99.99"));
            r2.setCurrency("EUR");
            paymentService.createPaymentLocally(r2);
        };
    }
}
