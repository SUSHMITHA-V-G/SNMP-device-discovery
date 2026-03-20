package com.example.devicediscovery.service;

import com.example.devicediscovery.model.Device;
import com.example.devicediscovery.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository repo;

    public List<Device> getAllDevices() {
        return repo.findAll();
    }

    public Device saveDevice(Device device) {
        return repo.save(device);
    }
}