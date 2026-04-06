package com.ssouz.AgendamentoOnline.models;

import java.util.UUID;

public class customerModel extends peopleModel{
    private UUID id;
    private String name;
    private String phone;

    @Override
    public UUID getId() {
        return id;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String getPhone() {
        return phone;
    }
    @Override
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    
}
