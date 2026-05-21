package com.spring.security.controllers;

import com.spring.security.models.ClienteModel;
import com.spring.security.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<ClienteModel> findAll(){
        return clienteService.findAll();
    }

    @PostMapping
    public ClienteModel criarCliente(@RequestBody ClienteModel cliente){
        return clienteService.criarCliente(cliente);
    }
}