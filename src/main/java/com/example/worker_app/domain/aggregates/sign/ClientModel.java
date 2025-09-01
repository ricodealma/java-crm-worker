package com.example.worker_app.domain.aggregates.sign;

import java.util.UUID;

public record ClientModel(
        UUID Id,
        String Name,
        String Email,
        String Company
) {
    public ClientModel() {
        this(null, "", "", "");
    }
}
