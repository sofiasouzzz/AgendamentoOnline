package com.ssouz.AgendamentoOnline.controller;

import com.ssouz.AgendamentoOnline.models.Employee;
import com.ssouz.AgendamentoOnline.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/helloWorld")
    public String helloWorld() {
        return "Hello World";
    }

    @GetMapping("/cadastro/{nome}/{phone}")
    public String cadastro(@PathVariable String nome, @PathVariable String phone){
        employeeService.add(new Employee(nome, phone));
        return "Funcionario cadastrado com sucesso \n Seja bem vinda " + nome;
    }

    @GetMapping("/listar")
    public List<Employee> listar(){
        return employeeService.findAll();
    }
}
