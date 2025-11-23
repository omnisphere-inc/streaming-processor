package com.omnisphere.streamingprocessor.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.streamingprocessor.client.CatalogworkerClient;
@RestController
@RequestMapping("/streamingprocessor")
public class StreamingprocessorController {
    private final CatalogworkerClient catalogworkerClient;
    public StreamingprocessorController(CatalogworkerClient catalogworkerClient) {
        this.catalogworkerClient = catalogworkerClient;
    }

    @GetMapping("/{id}")
    public String getStreamingprocessor(@PathVariable String id) {
        String catalogworkerData = catalogworkerClient.fetchCatalogworker(id);        return "streaming-processor data for ID: " + id;
    }
}
