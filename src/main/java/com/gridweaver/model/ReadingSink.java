package com.gridweaver.model;

public interface ReadingSink {

    void accept(DeviceReading reading);

}