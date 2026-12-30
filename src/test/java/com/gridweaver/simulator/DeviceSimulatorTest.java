package com.gridweaver.simulator;

import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;
import com.gridweaver.model.ReadingSink;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class DeviceSimulatorTest {

    @Test
    void shouldGenerateSolarReading() {
        assertGeneratedReading(DeviceType.SOLAR, 0.0, 10.0);
    }

    @Test
    void shouldGenerateBatteryReading() {
        assertGeneratedReading(DeviceType.BATTERY, 20.0, 100.0);
    }

    @Test
    void shouldGenerateMeterReading() {
        assertGeneratedReading(DeviceType.METER, 0.0, 15.0);
    }

    private void assertGeneratedReading(
            DeviceType type,
            double minValue,
            double maxValue) {

        AtomicReference<DeviceReading> reference = new AtomicReference<>();

        ReadingSink sink = reference::set;

        DeviceSimulator simulator = new DeviceSimulator(
                "DEVICE-001",
                type,
                sink
        );

        simulator.generateReading();

        DeviceReading reading = reference.get();

        assertNotNull(reading);
        assertEquals("DEVICE-001", reading.deviceId());
        assertEquals(type, reading.type());

        assertTrue(reading.value() >= minValue);
        assertTrue(reading.value() < maxValue);

        assertTrue(reading.timestampMillis() > 0);
    }
}