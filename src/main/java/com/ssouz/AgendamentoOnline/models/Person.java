package com.ssouz.AgendamentoOnline.models;

import java.util.UUID;

public interface Person {
    UUID getId();
    String getName();
    void setName(String name);
    String getPhone();
    void setPhone(String phone);
}
