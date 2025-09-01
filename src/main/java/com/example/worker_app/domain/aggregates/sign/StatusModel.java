package com.example.worker_app.domain.aggregates.sign;

public record StatusModel(
        int Id,
        String Description
) {
    public StatusModel() {
        this(0, "");
    }
}
