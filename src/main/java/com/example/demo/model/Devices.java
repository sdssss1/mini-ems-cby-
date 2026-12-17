package com.example.demo.model;

public class Devices {
    public String getDeviceId() {
        return deviceId;
    }

    public String getStationId() {
        return stationId;
    }

    public String getCode() {
        return code;
    }

    public boolean isOnline() {
        return online;
    }

    private String deviceId;
    private String stationId;
    private String code;
    private boolean online;

}
