package com.ssouz.AgendamentoOnline.models;

import java.util.UUID;

    public interface peopleModel {
        abstract UUID getId();
        abstract String getName();
        abstract void setName(String name);
        abstract String getPhone();
        abstract void setPhone(String phone);
}
