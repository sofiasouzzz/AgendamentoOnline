package com.ssouz.AgendamentoOnline.controller;

import com.ssouz.AgendamentoOnline.models.employeeModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/test")

public class testController {
    List<employeeModel> funcionarios = new ArrayList<>();
    @GetMapping("/helloWorld")
    public String helloWorld() {
        return "Hello World";
    }
    @GetMapping("/cadastro/{nome}/{phone}")

    public String cadastro(@PathVariable String nome, @PathVariable String phone){
        funcionarios.add(new employeeModel(nome, phone));
        return"Funcionario cadastrado com sucesso \n Seja bem vinda "+nome ;
    }

    @GetMapping("/listar")
    public List<employeeModel> listar(){
        return funcionarios;
    }



}
