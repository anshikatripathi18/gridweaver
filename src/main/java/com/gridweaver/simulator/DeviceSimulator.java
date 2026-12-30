package com.gridweaver.simulator;

import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;
import com.gridweaver.model.ReadingSink;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class DeviceSimulator {

    private final String deviceId;
    private final DeviceType type;
    private final ReadingSink readingSink;

    public DeviceSimulator(String deviceId, DeviceType type, ReadingSink readingSink) {
        if (deviceId == null || deviceId.isBlank()) {
            throw new IllegalArgumentException("Device ID cannot be empty");
        }

        this.deviceId = deviceId;
        this.type = Objects.requireNonNull(type, "Device type cannot be null");
        this.readingSink = Objects.requireNonNull(readingSink, "Reading sink cannot be null");
    }

    public void generateReading() {
        double value = generateValue();

        DeviceReading reading = new DeviceReading(
                deviceId,
                type,
                value,
                System.currentTimeMillis()
        );

        readingSink.accept(reading);
    }

    private double generateValue() {
        return switch (type) {
            case SOLAR -> generateSolarOutput();
            case BATTERY -> generateBatteryLevel();
            case METER -> generateMeterConsumption();
        };
    }

    private double generateSolarOutput() {
        return ThreadLocalRandom.current().nextDouble(0.0, 10.0);
    }

    private double generateBatteryLevel() {
        return ThreadLocalRandom.current().nextDouble(20.0, 100.0);
    }

    private double generateMeterConsumption() {
        return ThreadLocalRandom.current().nextDouble(0.0, 15.0);
    }
}