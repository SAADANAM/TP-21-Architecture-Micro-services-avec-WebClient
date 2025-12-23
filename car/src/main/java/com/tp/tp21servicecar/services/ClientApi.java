package com.tp.tp21servicecar.services;

import com.tp.tp21servicecar.entities.Client;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

// Service for fetching client data from the client microservice
@Service
public class ClientApi {

    private final WebClient.Builder webClientBuilder;

    public ClientApi(WebClient.Builder wcBuilder) {
        this.webClientBuilder = wcBuilder;
    }

    public Client findClientById(Long clientId) {
        return webClientBuilder.build()
                .get()
                .uri("http://SERVICE-CLIENT/api/clients/" + clientId)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }
}