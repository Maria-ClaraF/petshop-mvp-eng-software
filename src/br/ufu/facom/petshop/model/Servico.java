package br.ufu.facom.petshop.model;

public class Servico {
    private int idServico;
    private String nome;
    private String descricao;
    private double preco;
    private int duracaoMinutos;

    public Servico(int idServico, String nome, String descricao, double preco, int duracaoMinutos) {
        this.idServico = idServico;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getIdServico() {
        return idServico;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String toString() {
        return String.format("Serviço [ID=%d | Nome=%s | Preço=R$ %.2f | Duração=%d min | Desc=%s]",
                idServico, nome, preco, duracaoMinutos, descricao);
    }
}