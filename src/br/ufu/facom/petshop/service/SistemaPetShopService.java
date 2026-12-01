package br.ufu.facom.petshop.service;

import br.ufu.facom.petshop.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SistemaPetShopService {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Animal> animais = new ArrayList<>();
    private List<Servico> servicos = new ArrayList<>();
    private List<Agendamento> agendamentos = new ArrayList<>();

    private int proxIdCliente = 1;
    private int proxIdAnimal = 1;
    private int proxIdServico = 1;
    private int proxIdAgendamento = 1;

    // HU01 - Cadastrar cliente
    public Cliente cadastrarCliente(String nome, String telefone, String email, String endereco) {
        if (nome == null || nome.isBlank() || telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException("Nome e telefone são obrigatórios.");
        }
        Cliente cliente = new Cliente(proxIdCliente++, nome.trim(), telefone.trim(), email, endereco);
        clientes.add(cliente);
        return cliente;
    }

    // HU02 - Consultar dados de cliente
    public List<Cliente> consultarClientes(String termoBusca) {
        if (termoBusca == null || termoBusca.isBlank()) {
            return new ArrayList<>(clientes);
        }
        String termo = termoBusca.toLowerCase().trim();
        return clientes.stream()
                .filter(c -> c.getNome().toLowerCase().contains(termo)
                        || c.getTelefone().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    // HU03 - Alterar dados de cliente
    public boolean alterarCliente(int idCliente, String nome, String telefone, String email, String endereco) {
        Cliente cliente = buscarClientePorId(idCliente);
        if (cliente == null) {
            return false;
        }
        if (nome != null && !nome.isBlank()) cliente.setNome(nome.trim());
        if (telefone != null && !telefone.isBlank()) cliente.setTelefone(telefone.trim());
        if (email != null) cliente.setEmail(email.trim());
        if (endereco != null) cliente.setEndereco(endereco.trim());
        return true;
    }

    // HU04 - Cadastrar animal vinculado a cliente
    public Animal cadastrarAnimal(String nome, String especie, String raca, String sexo,
                                  LocalDate dataNascimento, String observacoes, int idCliente) {
        Cliente cliente = buscarClientePorId(idCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente responsável não encontrado. Cadastre o cliente primeiro.");
        }
        if (nome == null || nome.isBlank() || especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("Nome e espécie do animal são obrigatórios.");
        }
        Animal animal = new Animal(proxIdAnimal++, nome.trim(), especie.trim(), raca, sexo,
                dataNascimento, observacoes, cliente);
        animais.add(animal);
        cliente.adicionarAnimal(animal);
        return animal;
    }

    // HU05 - Consultar dados de animal
    public List<Animal> consultarAnimais(String termoBusca) {
        if (termoBusca == null || termoBusca.isBlank()) {
            return new ArrayList<>(animais);
        }
        String termo = termoBusca.toLowerCase().trim();
        return animais.stream()
                .filter(a -> a.getNome().toLowerCase().contains(termo)
                        || a.getEspecie().toLowerCase().contains(termo)
                        || a.getCliente().getNome().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    // HU06 - Cadastrar serviços
    public Servico cadastrarServico(String nome, String descricao, double preco, int duracaoMinutos) {
        if (nome == null || nome.isBlank() || preco < 0 || duracaoMinutos <= 0) {
            throw new IllegalArgumentException("Dados do serviço inválidos.");
        }
        Servico servico = new Servico(proxIdServico++, nome.trim(), descricao, preco, duracaoMinutos);
        servicos.add(servico);
        return servico;
    }

    // HU07 - Consultar serviços
    public List<Servico> consultarServicos() {
        return new ArrayList<>(servicos);
    }

    // UC12 / Apoio a HU08 e HU10 - Verificar disponibilidade
    public boolean verificarDisponibilidade(LocalDate data, LocalTime horario, Integer idAgendamentoIgnorado) {
        for (Agendamento ag : agendamentos) {
            if (idAgendamentoIgnorado != null && ag.getIdAgendamento() == idAgendamentoIgnorado) {
                continue;
            }
            if (ag.isAtivo() && ag.getData().equals(data) && ag.getHorario().equals(horario)) {
                return false;
            }
        }
        return true;
    }

    // HU08 - Realizar agendamento
    public Agendamento realizarAgendamento(int idCliente, int idAnimal, int idServico,
                                           LocalDate data, LocalTime horario, String observacoes) {
        Cliente cliente = buscarClientePorId(idCliente);
        Animal animal = buscarAnimalPorId(idAnimal);
        Servico servico = buscarServicoPorId(idServico);

        if (cliente == null) throw new IllegalArgumentException("Cliente não encontrado.");
        if (animal == null) throw new IllegalArgumentException("Animal não encontrado.");
        if (servico == null) throw new IllegalArgumentException("Serviço não encontrado.");
        if (animal.getCliente().getIdCliente() != cliente.getIdCliente()) {
            throw new IllegalArgumentException("O animal selecionado não pertence ao cliente informado.");
        }
        if (!verificarDisponibilidade(data, horario, null)) {
            throw new IllegalStateException("Horário já ocupado para a data selecionada.");
        }

        Agendamento agendamento = new Agendamento(proxIdAgendamento++, data, horario, observacoes,
                cliente, animal, servico);
        agendamentos.add(agendamento);
        return agendamento;
    }

    // HU09 - Consultar agendamentos
    public List<Agendamento> consultarAgendamentos(LocalDate dataFiltro) {
        if (dataFiltro == null) {
            return new ArrayList<>(agendamentos);
        }
        return agendamentos.stream()
                .filter(ag -> ag.getData().equals(dataFiltro))
                .collect(Collectors.toList());
    }

    // HU10 - Alterar agendamento
    public boolean alterarAgendamento(int idAgendamento, LocalDate novaData, LocalTime novoHorario, Integer idNovoServico) {
        Agendamento ag = buscarAgendamentoPorId(idAgendamento);
        if (ag == null || !ag.isAtivo()) {
            return false;
        }
        LocalDate dataFinal = (novaData != null) ? novaData : ag.getData();
        LocalTime horaFinal = (novoHorario != null) ? novoHorario : ag.getHorario();
        Servico servicoFinal = (idNovoServico != null) ? buscarServicoPorId(idNovoServico) : ag.getServico();

        if (servicoFinal == null) {
            return false;
        }
        if (!verificarDisponibilidade(dataFinal, horaFinal, idAgendamento)) {
            throw new IllegalStateException("Novo horário indisponível.");
        }

        ag.alterar(dataFinal, horaFinal, servicoFinal);
        return true;
    }

    // HU11 - Cancelar agendamento
    public boolean cancelarAgendamento(int idAgendamento) {
        Agendamento ag = buscarAgendamentoPorId(idAgendamento);
        if (ag == null) {
            return false;
        }
        ag.cancelar();
        return true;
    }

    // HU12 - Profissional consultar agendamentos (atendimentos ativos)
    public List<Agendamento> consultarAgendamentosProfissional(LocalDate dataFiltro) {
        return agendamentos.stream()
                .filter(Agendamento::isAtivo)
                .filter(ag -> dataFiltro == null || ag.getData().equals(dataFiltro))
                .collect(Collectors.toList());
    }

    private Cliente buscarClientePorId(int id) {
        return clientes.stream().filter(c -> c.getIdCliente() == id).findFirst().orElse(null);
    }

    private Animal buscarAnimalPorId(int id) {
        return animais.stream().filter(a -> a.getIdAnimal() == id).findFirst().orElse(null);
    }

    private Servico buscarServicoPorId(int id) {
        return servicos.stream().filter(s -> s.getIdServico() == id).findFirst().orElse(null);
    }

    private Agendamento buscarAgendamentoPorId(int id) {
        return agendamentos.stream().filter(ag -> ag.getIdAgendamento() == id).findFirst().orElse(null);
    }
}