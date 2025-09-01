package com.example.worker_app.domain.aggregates.sign;

public record ContractRequest(
        Content Content
) {
    public ContractRequest() {
        this(new Content());
    }
}

