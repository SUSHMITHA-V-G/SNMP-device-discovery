package com.example.devicediscovery.controller;

import com.example.devicediscovery.model.Device;
import com.example.devicediscovery.model.InterfaceDetails;
import com.example.devicediscovery.service.DeviceService;
import com.example.devicediscovery.service.SnmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    @Autowired
    private DeviceService service;

    @Autowired
    private SnmpService snmpService;  // 👈 ADD THIS

    @GetMapping
    public List<Device> getAllDevices() {
        return service.getAllDevices();
    }

    // 👇 ADD THIS METHOD
    @GetMapping("/discover")
    public String discoverDevice() {

    String name = snmpService.getSystemName("127.0.0.1");

    Device d = new Device();
    d.setIpAddress("127.0.0.1");
    d.setName(name);

    // 👇 NEW PART
    List<InterfaceDetails> interfaces = snmpService.getInterfaces("127.0.0.1");

    for (InterfaceDetails i : interfaces) {
        i.setDevice(d);
    }

    d.setInterfaces(interfaces);

    service.saveDevice(d);

    return "Device + Interfaces saved";
}
}