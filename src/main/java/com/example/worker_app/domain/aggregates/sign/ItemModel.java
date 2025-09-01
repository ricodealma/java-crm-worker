package com.example.worker_app.domain.aggregates.sign;

import java.util.UUID;

public record ItemModel(
        UUID Id,
        UUID ProposalId,
        String Name,
        int Quantity,
        double UnitPrice
) {
}
