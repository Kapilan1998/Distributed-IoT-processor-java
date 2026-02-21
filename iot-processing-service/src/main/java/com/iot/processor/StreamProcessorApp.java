package com.iot.processor;

import com.iot.common.model.SensorEvent;
import org.apache.kafka.streams.kstream.KStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.function.Function;

@SpringBootApplication
public class StreamProcessorApp {

    public static void main(String[] args) {
        SpringApplication.run(StreamProcessorApp.class, args);
    }

    @Bean
    public Function<KStream<String, SensorEvent>, KStream<String, SensorEvent>> processTelemetry() {
        return input -> input
                .filter((key, value) -> {
                    if (value.getTemperature() > 80.0) {
                        System.out.println("CRITICAL TEMP DETECTED on Device: " + value.getDeviceId());
                        return true;
                    }
                    return false;
                });
        // Result is sent to "iot-alerts" topic defined in yml
    }
}
