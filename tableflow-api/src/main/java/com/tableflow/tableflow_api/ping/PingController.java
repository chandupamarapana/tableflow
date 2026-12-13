package com.tableflow.tableflow_api.ping;

import java.time.Instant;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ping")
public class PingController {

    private static final String SERVICE_NAME = "tableflow-api";

    @GetMapping
    public PingResponse ping() {
        return new PingResponse("ok", SERVICE_NAME, Instant.now());
    }
}
