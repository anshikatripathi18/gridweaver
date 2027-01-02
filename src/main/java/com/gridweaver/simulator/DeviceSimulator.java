
package com.gridweaver.simulator;

import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;
import com.gridweaver.model.ReadingSink;

import java.util.Random;

public class DeviceSimulator {

    private final Random random = new Random();

    public DeviceReading generateReading(String deviceId, DeviceType type) {

        double value;

        switch (type) {
            case SOLAR -> value = random.nextDouble(0, 10);
            case BATTERY -> value = random.nextDouble(0, 100);
            case METER -> value = random.nextDouble(0, 15);
            default -> throw new IllegalArgumentException("Invalid device type");
        }

        return new DeviceReading(
                deviceId,
                type,
                value,
                System.currentTimeMillis()
        );
    }

    public void startDevice(
            String deviceId,
            DeviceType type,
            ReadingSink sink,
            long intervalMillis
    ) {

        if (intervalMillis <= 0) {
            throw new IllegalArgumentException(
                    "Interval must be greater than zero"
            );
        }

        Thread.startVirtualThread(() -> {

            while (!Thread.currentThread().isInterrupted()) {

                DeviceReading reading = generateReading(deviceId, type);

                sink.accept(reading);

                try {
                    Thread.sleep(intervalMillis);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
    }
}
