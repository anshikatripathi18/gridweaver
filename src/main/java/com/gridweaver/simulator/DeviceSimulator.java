package com.gridweaver.simulator;

import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;

import java.util.Random;

public class DeviceSimulator {

    private final Random random = new Random();

    public DeviceReading generateReading(String deviceId, DeviceType type) {

        double value;

        switch (type) {
            case SOLAR -> value = random.nextDouble(0, 10);
            case BATTERY -> value = random.nextDouble(0, 100);
            case METER -> value = random.nextDouble(0, 15);
            default -> value = 0;
        }

        return new DeviceReading(
                deviceId,
                type,
                value,
                System.currentTimeMillis()
        );
    }
}