package com.ssouz.AgendamentoOnline.services;

    abstract class crudService {
        abstract <T> T add();
        abstract <T> T read();
        abstract boolean update();
        abstract boolean delete();
}
