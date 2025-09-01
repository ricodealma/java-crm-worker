package com.example.worker_app.infra.sign;

import com.example.worker_app.domain.aggregates.sign.ContractRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.UUID;

@Service
public class SignServiceClient {

    private final WebClient webClient;

    public SignServiceClient(
            @Value("${sign.api.base-url}") String baseUrl,
            @Value("${sign.api.token}") String token) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("X-Api-Header", token)
                .build();
    }

    public void sendContract(ContractRequest contractRequest) {
        String idempotencyKey = UUID.randomUUID().toString();

        webClient.post()
                .uri("/v1/contract")
                .header("Idempotency-Key", idempotencyKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(contractRequest)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> System.out.println("Contrato enviado com sucesso: " + response))
                .doOnError(error -> System.err.println("Erro ao enviar contrato: " + error.getMessage()))
                .block();
    }
}
