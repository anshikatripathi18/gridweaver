package com.gridweaver.model;

public record DeviceReading(
        String deviceId,
        DeviceType type,
        double value,
        long timestampMillis
) {
}