package com.example.worker_app.domain.aggregates;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProposalNotification(
        String EventType,
        ProposalModel Data,
        Instant Timestamp
) {
    public record ProposalModel(
            UUID Id,
            int StatusId,
            UUID ClientId,
            StatusModel Status,
            ClientModel Client,
            List<ItemModel> Items
    ) {}

    public record ItemModel(
            UUID Id,
            UUID ProposalId,
            String Name,
            int Quantity,
            double UnitPrice
    ) {}

    public record ClientModel(
            UUID Id,
            String Name,
            String Email,
            String Company
    ) {}

    public record StatusModel(
            int Id,
            String Description
    ) {}
}
