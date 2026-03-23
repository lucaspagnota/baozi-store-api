package com.example.baozi.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private LocalDate clienteDesde;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public LocalDate getclienteDesde() { return clienteDesde; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setclienteDesde(LocalDate clienteDesde) { this.clienteDesde = clienteDesde; }
}