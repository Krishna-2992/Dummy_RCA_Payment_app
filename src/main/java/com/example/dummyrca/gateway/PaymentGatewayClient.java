package com.example.dummyrca.gateway;

import com.example.dummyrca.model.Payment;

import java.util.concurrent.TimeoutException;

public interface PaymentGatewayClient {
    void process(Payment payment) throws TimeoutException;
}
