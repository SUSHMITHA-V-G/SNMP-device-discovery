package com.example.devicediscovery;

import com.example.devicediscovery.model.Device;
import com.example.devicediscovery.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class DevicediscoveryApplication {

	@Autowired
	private DeviceRepository repo;

	public static void main(String[] args) {
		SpringApplication.run(DevicediscoveryApplication.class, args);
	}

	@PostConstruct
	public void insertData() {
		Device d = new Device();
		d.setIpAddress("192.168.1.1");
		d.setName("Local Device");

		repo.save(d);

		System.out.println("✅ Data Inserted");
	}
}