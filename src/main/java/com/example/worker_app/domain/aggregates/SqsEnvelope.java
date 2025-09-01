package com.example.worker_app.domain.aggregates;

public record SqsEnvelope(
        String Type,
        String MessageId,
        String SequenceNumber,
        String TopicArn,
        String Message,     // <- aqui vem o JSON real como string
        String Timestamp,
        String UnsubscribeURL
) {}
