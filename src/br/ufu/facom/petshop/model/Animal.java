package br.ufu.facom.petshop.model;

import java.time.LocalDate;

public class Animal {
    private int idAnimal;
    private String nome;
    private String especie;
    private String raca;
    private String sexo;
    private LocalDate dataNascimento;
    private String observacoes;
    private Cliente cliente;

    public Animal(int idAnimal, String nome, String especie, String raca, String sexo,
                  LocalDate dataNascimento, String observacoes, Cliente cliente) {
        this.idAnimal = idAnimal;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.observacoes = observacoes;
        this.cliente = cliente;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public String getSexo() {
        return sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        String responsavel = (cliente != null) ? cliente.getNome() : "Sem responsável";
        return String.format("Animal [ID=%d | Nome=%s | Espécie=%s | Raça=%s | Sexo=%s | Nasc=%s | Tutor=%s | Obs=%s]",
                idAnimal, nome, especie, raca, sexo, dataNascimento, responsavel, observacoes);
    }
}