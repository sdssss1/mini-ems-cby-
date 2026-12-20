package com.example.demo.service;

import com.example.demo.model.Devices;

import java.util.ArrayList;
import java.util.List;

public class DeviceService {
    Devices device1 = new Devices();
    Devices device2 = new Devices();
    Devices device3 = new Devices();

    public DeviceService(){
        device1.setStationId("1");
        device1.setCode("PCS-01");
        device1.setDeviceId("101");
        device1.setOnline(true);

        device2.setStationId("1");
        device2.setCode("BMS-01");
        device2.setDeviceId("102");
        device2.setOnline(false);

        device3.setStationId("2");
        device3.setCode("PCS-02");
        device3.setDeviceId("103");
        device3.setOnline(true);
        devicesList.add(device1);
        devicesList.add(device2);
        devicesList.add(device3);
    }
    List<Devices> devicesList=new ArrayList<>();
    public List<Devices> pick(String stationId){
        List<Devices> result =new ArrayList<>();
        for()
        return result;

    }



}
