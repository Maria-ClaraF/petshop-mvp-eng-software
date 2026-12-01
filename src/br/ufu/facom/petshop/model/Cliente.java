package br.ufu.facom.petshop.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int idCliente;
    private String nome;
    private String telefone;
    private String email;
    private String endereco;
    private List<Animal> animais;

    public Cliente(int idCliente, String nome, String telefone, String email, String endereco) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.animais = new ArrayList<>();
    }

    public void adicionarAnimal(Animal animal) {
        if (animal != null && !this.animais.contains(animal)) {
            this.animais.add(animal);
        }
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    @Override
    public String toString() {
        return String.format("Cliente [ID=%d | Nome=%s | Tel=%s | Email=%s | Endereço=%s | Qtd Animais=%d]",
                idCliente, nome, telefone, email, endereco, animais.size());
    }
}