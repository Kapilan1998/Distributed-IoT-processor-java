package com.iot.ingestion;

import com.iot.common.model.SensorEvent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@SpringBootApplication
@RestController
@RequestMapping("/v1/telemetry")
public class IngestionApp {

    private final StreamBridge streamBridge;

    public IngestionApp(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public static void main(String[] args) {
        SpringApplication.run(IngestionApp.class, args);
    }

    @PostMapping
    public Mono<String> receiveData(@RequestBody SensorEvent event) {
        // Asynchronously send to Kafka topic "iot-raw-data"
        streamBridge.send("ingest-out-0", event);
        return Mono.just("Accepted");
    }
}