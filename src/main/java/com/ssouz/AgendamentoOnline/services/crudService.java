package com.ssouz.AgendamentoOnline.services;

    interface crudService {
         <T> T add();
         <T> T read();
         boolean update();
         boolean delete();
}
