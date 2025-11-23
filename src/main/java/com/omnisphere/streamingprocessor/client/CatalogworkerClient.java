package com.omnisphere.streamingprocessor.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class CatalogworkerClient {

    private final WebClient client = WebClient.create("http://catalog-worker:8080");

    public String fetchCatalogworker(String id) {
        return client.get()
                .uri("/v2/catalogworker/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
