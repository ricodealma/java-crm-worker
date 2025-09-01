package com.example.worker_app.domain.service;

import com.example.worker_app.domain.aggregates.SqsEnvelope;
import com.example.worker_app.domain.aggregates.ProposalNotification;
import com.example.worker_app.domain.aggregates.sign.ClientModel;
import com.example.worker_app.domain.aggregates.sign.Content;
import com.example.worker_app.domain.aggregates.sign.ContractRequest;
import com.example.worker_app.domain.aggregates.sign.ItemModel;
import com.example.worker_app.infra.sign.SignServiceClient;
import com.example.worker_app.infra.sns.SqsReceiverService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationProcessor {

    private final SqsReceiverService sqsReceiverService;
    private final SignServiceClient signServiceClient;
    private final ObjectMapper objectMapper;

    public NotificationProcessor(SqsReceiverService sqsReceiverService, SignServiceClient signServiceClient) {
        this.sqsReceiverService = sqsReceiverService;
        this.signServiceClient = signServiceClient;
        this.objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void handle() {
        List<Message> messages = sqsReceiverService.receiveMessages(null, null);

        if (messages.isEmpty()) {
            System.out.println("Nenhuma mensagem recebida.");
            return;
        }

        for (Message sqsMessage : messages) {
            try {
                SqsEnvelope envelope = objectMapper.readValue(sqsMessage.body(), SqsEnvelope.class);
                ProposalNotification notification = objectMapper.readValue(envelope.Message(), ProposalNotification.class);

                if ("ProposalSentToSign".equals(notification.EventType())) {
                    var data = notification.Data();

                    var content = new Content(
                            data.Id(),
                            data.StatusId(),
                            data.ClientId(),
                            data.Status() == null ? null : new com.example.worker_app.domain.aggregates.sign.StatusModel(
                                    data.Status().Id(),
                                    data.Status().Description()
                            ),
                            new ClientModel(
                                    data.Client().Id(),
                                    data.Client().Name(),
                                    data.Client().Email(),
                                    data.Client().Company()
                            ),
                            data.Items().stream()
                                    .map(it -> new ItemModel(
                                            it.Id(),
                                            it.ProposalId(),
                                            it.Name(),
                                            it.Quantity(),
                                            it.UnitPrice()
                                    ))
                                    .toList()
                    );

                    var contractRequest = new ContractRequest(content);

                    signServiceClient.sendContract(contractRequest);

                    System.out.println("Contrato enviado ao microservice de assinatura.");
                }

            } catch (Exception e) {
                System.err.println("Erro ao processar mensagem: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}