package com.ssouz.AgendamentoOnline.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class ServiceProvided {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID serviceId;
    private String serviceName;
    private int servicePeriod;
    private BigDecimal serviceValue;

    public ServiceProvided() {
    }

    public ServiceProvided(String serviceName, int servicePeriod, BigDecimal serviceValue) {
        this.serviceName = serviceName;
        this.servicePeriod = servicePeriod;
        this.serviceValue = serviceValue;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public void setServiceId(UUID serviceId) {
        this.serviceId = serviceId;
    }
    
    public String getServiceName() {
        return serviceName;
    }
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    public int getServicePeriod() {
        return servicePeriod;
    }
    public void setServicePeriod(int servicePeriod) {
        this.servicePeriod = servicePeriod;
    }
    public BigDecimal getServiceValue() {
        return serviceValue;
    }
    public void setServiceValue(BigDecimal serviceValue) {
        this.serviceValue = serviceValue;
    }

}
