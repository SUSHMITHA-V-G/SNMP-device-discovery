package com.example.devicediscovery.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "device")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ipAddress;
    private String name;

    // 👇 ADD THIS (One Device → Many Interfaces)
    @OneToMany(mappedBy = "device", cascade = CascadeType.ALL)
    private List<InterfaceDetails> interfaces;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<InterfaceDetails> getInterfaces() {
        return interfaces;
    }

    public void setInterfaces(List<InterfaceDetails> interfaces) {
        this.interfaces = interfaces;
    }
}