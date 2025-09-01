package com.example.worker_app.infra.sns;

import com.example.worker_app.config.AwsEnvironmentConfig;
import org.springframework.stereotype.Service;

import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageResponse;
import software.amazon.awssdk.services.sqs.model.SqsException;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class SqsReceiverService {

    private final SqsClient sqsClient;
    private final AwsEnvironmentConfig config;

    public SqsReceiverService(SqsClient sqsClient, AwsEnvironmentConfig config) {
        this.sqsClient = sqsClient;
        this.config = config;
    }

    public List<Message> receiveMessages(String queueUrl, Integer maxMessages) {
        System.out.println("Queue URL: " + config.getQueueUrl());
        System.out.println("Max messages: " + config.getMaxNumberOfMessages());

        try {
            ReceiveMessageRequest request = ReceiveMessageRequest.builder()
                    .queueUrl(Optional.ofNullable(queueUrl).orElse(config.getQueueUrl()))
                    .maxNumberOfMessages(Optional.ofNullable(maxMessages).orElse(config.getMaxNumberOfMessages()))
                    .waitTimeSeconds(10)
                    .visibilityTimeout(50)
                    .build();

            ReceiveMessageResponse response = sqsClient.receiveMessage(request);
            return response.messages();

        } catch (SqsException e) {
            // Log ou tratamento apropriado
            return Collections.emptyList();
        }
    }
}
