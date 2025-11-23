package com.omnisphere.streamingprocessor.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.streamingprocessor.client.CatalogworkerClient;
@RestController
@RequestMapping("/v2")
public class StreamingprocessorController {
    private final CatalogworkerClient catalogworkerClient;
    public StreamingprocessorController(String unusedParam, CatalogworkerClient catalogworkerClient) {
        this.catalogworkerClient = catalogworkerClient;
    }

    @GetMapping("/{id}")
    public String getStreamingprocessor(String unusedParam, @PathVariable String id) {
        String catalogworkerData = catalogworkerClient.fetchCatalogworker(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
