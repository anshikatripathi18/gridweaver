
package com.gridweaver.simulator;
import com.gridweaver.model.DeviceReading;
import com.gridweaver.model.DeviceType;
import com.gridweaver.model.ReadingSink;

    public class DeviceSimulator {

        private final String deviceId;
        private final DeviceType type;
        private final ReadingSink readingSink;

        public DeviceSimulator(String deviceId, DeviceType type, ReadingSink readingSink) {
            this.deviceId = deviceId;
            this.type = type;
            this.readingSink = readingSink;
        }

            // Existing fields and constructor

        public void generateReading() {
            double value = Math.random() * 100;

            DeviceReading reading = new DeviceReading(
                    deviceId,
                    type,
                    value,
                    System.currentTimeMillis()
            );

            readingSink.accept(reading);
            }
        }
