package br.ufu.facom.petshop.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {
    private int idAgendamento;
    private LocalDate data;
    private LocalTime horario;
    private StatusAgendamento status;
    private String observacoes;
    private Cliente cliente;
    private Animal animal;
    private Servico servico;

    public Agendamento(int idAgendamento, LocalDate data, LocalTime horario, String observacoes,
                       Cliente cliente, Animal animal, Servico servico) {
        this.idAgendamento = idAgendamento;
        this.data = data;
        this.horario = horario;
        this.status = StatusAgendamento.AGENDADO;
        this.observacoes = observacoes;
        this.cliente = cliente;
        this.animal = animal;
        this.servico = servico;
    }

    public void alterar(LocalDate novaData, LocalTime novoHorario, Servico novoServico) {
        if (novaData != null) {
            this.data = novaData;
        }
        if (novoHorario != null) {
            this.horario = novoHorario;
        }
        if (novoServico != null) {
            this.servico = novoServico;
        }
    }

    public void cancelar() {
        this.status = StatusAgendamento.CANCELADO;
    }

    public boolean isAtivo() {
        return this.status == StatusAgendamento.AGENDADO;
    }

    public int getIdAgendamento() {
        return idAgendamento;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Servico getServico() {
        return servico;
    }

    @Override
    public String toString() {
        return String.format("Agendamento [ID=%d | Data=%s | Hora=%s | Status=%s | Cliente=%s | Animal=%s (%s) | Serviço=%s]",
                idAgendamento, data, horario, status,
                cliente.getNome(), animal.getNome(), animal.getEspecie(), servico.getNome());
    }
}