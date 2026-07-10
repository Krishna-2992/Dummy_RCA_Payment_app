package com.example.dummyrca.model;

import java.math.BigDecimal;

public class PaymentRequest {
    private BigDecimal amount;
    private String currency;

    public PaymentRequest() {}

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
