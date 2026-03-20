package com.example.devicediscovery.service;

import com.example.devicediscovery.model.InterfaceDetails;
import org.snmp4j.*;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.mp.SnmpConstants;
import org.snmp4j.smi.*;
import org.snmp4j.transport.DefaultUdpTransportMapping;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SnmpService {

    // ✅ Already existing method
    public String getSystemName(String ip) {
        try {
            TransportMapping<UdpAddress> transport = new DefaultUdpTransportMapping();
            Snmp snmp = new Snmp(transport);
            transport.listen();

            CommunityTarget target = new CommunityTarget();
            target.setCommunity(new OctetString("public"));
            target.setAddress(new UdpAddress(ip + "/161"));
            target.setRetries(2);
            target.setTimeout(1500);
            target.setVersion(SnmpConstants.version2c);

            PDU pdu = new PDU();
            pdu.add(new VariableBinding(new OID("1.3.6.1.2.1.1.5.0")));
            pdu.setType(PDU.GET);

            ResponseEvent event = snmp.send(pdu, target);

            if (event.getResponse() != null) {
                return event.getResponse().get(0).getVariable().toString();
            }

            snmp.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "SNMP Failed";
    }

    // ✅ ADD THIS METHOD BELOW (new)
    public List<InterfaceDetails> getInterfaces(String ip) {

        List<InterfaceDetails> list = new ArrayList<>();

        // 🔹 Dummy data (for now)
        InterfaceDetails i1 = new InterfaceDetails();
        i1.setName("eth0");
        i1.setType("Ethernet");
        i1.setBandwidth("1000 Mbps");
        i1.setInterfaceIndex(1);

        InterfaceDetails i2 = new InterfaceDetails();
        i2.setName("wlan0");
        i2.setType("Wireless");
        i2.setBandwidth("300 Mbps");
        i2.setInterfaceIndex(2);

        list.add(i1);
        list.add(i2);

        return list;
    }
}