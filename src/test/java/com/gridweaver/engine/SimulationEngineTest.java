package com.gridweaver.engine;

import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;
import com.gridweaver.model.ReadingSink;
import com.gridweaver.simulator.DeviceSimulator;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static org.junit.jupiter.api.Assertions.*;

class SimulationEngineTest {

    @Test
    void shouldRunMultipleSimulators() {
        List<DeviceReading> readings = new CopyOnWriteArrayList<>();

        List<Boolean> virtualThreadChecks = new CopyOnWriteArrayList<>();

        ReadingSink sink = reading -> {
            virtualThreadChecks.add(Thread.currentThread().isVirtual());
            readings.add(reading);
        };

        DeviceSimulator solar = new DeviceSimulator(
                "SOLAR-001", DeviceType.SOLAR, sink
        );

        DeviceSimulator battery = new DeviceSimulator(
                "BATTERY-001", DeviceType.BATTERY, sink
        );

        DeviceSimulator meter = new DeviceSimulator(
                "METER-001", DeviceType.METER, sink
        );

        List<DeviceSimulator> simulators = List.of(
                solar, battery, meter
        );
        try (SimulationEngine engine = new SimulationEngine()) {
            engine.runSimulators(simulators);
        }
        assertEquals(3, readings.size());

        assertTrue(readings.stream()
                .anyMatch(reading -> reading.deviceId().equals("SOLAR-001")));

        assertTrue(readings.stream()
                .anyMatch(reading -> reading.deviceId().equals("BATTERY-001")));

        assertTrue(readings.stream()
                .anyMatch(reading -> reading.deviceId().equals("METER-001")));

        assertEquals(3, virtualThreadChecks.size());

        assertTrue(virtualThreadChecks.stream()
                .allMatch(isVirtual -> isVirtual));
    }

}