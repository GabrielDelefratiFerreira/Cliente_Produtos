package com.spring.security.services;

import com.spring.security.models.ClienteModel;
import com.spring.security.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteModel> findAll(){
        return clienteRepository.findAll();
    }

    public ClienteModel criarCliente(ClienteModel cliente) {
        return clienteRepository.save(cliente);
    }
}