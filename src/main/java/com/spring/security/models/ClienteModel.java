package com.spring.security.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "tbl_clientes")
@Data
public class ClienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Produto> produtoList;
}