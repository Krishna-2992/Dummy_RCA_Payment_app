package com.example.dummyrca.model;

import java.time.Instant;
import java.util.UUID;

public class PaymentResponse {
    private UUID id;
    private String status;
    private Instant createdAt;

    public PaymentResponse() {}

    public PaymentResponse(UUID id, String status, Instant createdAt) {
        this.id = id;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
