package com.ssouz.AgendamentoOnline.models;

import java.math.BigDecimal;
import java.util.UUID;

public class servicesProvidedModel {
    private final UUID serviceId;
    private String serviceName;
    private int servicePeriod;
    private BigDecimal serviceValue;


    
    public servicesProvidedModel(String serviceName, int servicePeriod, BigDecimal serviceValue) {
        this.serviceName = serviceName;
        this.servicePeriod = servicePeriod;
        this.serviceValue = serviceValue;
        serviceId = UUID.randomUUID();
    }

    
    public UUID getServiceId() {
        return serviceId;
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
