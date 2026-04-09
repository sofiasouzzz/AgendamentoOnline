package com.ssouz.AgendamentoOnline.models;

import java.util.UUID;

public class customerModel implements peopleModel {
    private final UUID id;
    private String name;
    private String phone;

    public customerModel(String name, String phone) {
        this.name = name;
        this.phone = phone;
        id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

}
