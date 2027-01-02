package com.gridweaver.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "gridweaver.simulator")
public class SimulatorProperties {

    private int devicesPerType = 3;

    private long intervalMs = 1000;

    public int getDevicesPerType() {
        return devicesPerType;
    }

    public void setDevicesPerType(int devicesPerType) {
        this.devicesPerType = devicesPerType;
    }

    public long getIntervalMs() {
        return intervalMs;
    }

    public void setIntervalMs(long intervalMs) {
        this.intervalMs = intervalMs;
    }
}