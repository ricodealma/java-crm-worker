package com.example.worker_app.domain.aggregates.sign;


import java.util.List;
import java.util.UUID;

public record Content(
        UUID Id,
        int StatusId,
        UUID ClientId,
        StatusModel Status,
        ClientModel Client,
        List<ItemModel> Items
) {
    public Content() {
        this(null, 0, null, null, new ClientModel(), List.of());
    }
}
