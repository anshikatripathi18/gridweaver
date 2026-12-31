
package com.gridweaver.model;

import java.util.Objects;

public record DeviceReading(
        String deviceId,
        DeviceType type,
        double value,
        long timestampMillis
) {
    public DeviceReading {
        if (deviceId == null || deviceId.isBlank()) {
            throw new IllegalArgumentException("Device ID cannot be empty");
        }

        Objects.requireNonNull(type, "Device type cannot be null");

        if (timestampMillis < 0) {
            throw new IllegalArgumentException("Timestamp cannot be negative");
        }
    }
}
