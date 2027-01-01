package com.gridweaver.engine;

import com.gridweaver.simulator.DeviceSimulator;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimulationEngine implements AutoCloseable {

    private final ExecutorService executor =
            Executors.newVirtualThreadPerTaskExecutor();

    public void runSimulator(DeviceSimulator simulator) {
        executor.submit(simulator::generateReading);
    }

    public void runSimulators(List<DeviceSimulator> simulators) {
        for (DeviceSimulator simulator : simulators) {
            runSimulator(simulator);
        }
    }

    @Override
    public void close() {
        executor.close();
    }
}