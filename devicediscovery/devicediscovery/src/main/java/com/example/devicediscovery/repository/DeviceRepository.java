package com.example.devicediscovery.repository;

import com.example.devicediscovery.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}