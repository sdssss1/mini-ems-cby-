package com.example.demo.model;

public class Devices {
    public String getDeviceId() {
        return deviceId;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setStationId(String stationId) {
        this.stationId = stationId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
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
