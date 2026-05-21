package com.spring.security.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Produto {

    @Id

    private Long id;
    private String nome;
    private double preco;
}