package com.iot.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SensorEvent {
    private String deviceId;
    private double temperature;
    private double humidity;
    private long timestamp;
    private String status;
}