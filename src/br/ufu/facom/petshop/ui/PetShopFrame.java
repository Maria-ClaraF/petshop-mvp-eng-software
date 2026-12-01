package br.ufu.facom.petshop.ui;

import br.ufu.facom.petshop.model.*;
import br.ufu.facom.petshop.service.SistemaPetShopService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class PetShopFrame extends JFrame {

    private final SistemaPetShopService sistema;

    // Paleta de cores
    private static final Color COR_PRIMARIA = new Color(37, 99, 235);
    private static final Color COR_SECUNDARIA = new Color(16, 185, 129);
    private static final Color COR_PERIGO = new Color(220, 38, 38);
    private static final Color COR_FUNDO = new Color(248, 250, 252);
    private static final Color COR_CARD = Color.WHITE;
    private static final Color COR_BORDA = new Color(226, 232, 240);
    private static final Color COR_TEXTO = new Color(30, 41, 59);

    // Cards de resumo no topo
    private JLabel lblTotalClientes;
    private JLabel lblTotalAnimais;
    private JLabel lblTotalServicos;
    private JLabel lblTotalAgendamentos;

    // Tabelas
    private DefaultTableModel modelClientes;
    private DefaultTableModel modelAnimais;
    private DefaultTableModel modelServicos;
    private DefaultTableModel modelAgendamentos;
    private DefaultTableModel modelProfissional;

    public PetShopFrame(SistemaPetShopService sistema) {
        this.sistema = sistema;
        configurarJanela();
        popularDadosIniciais();
        montarInterface();
        atualizarTudo();
    }

    private void configurarJanela() {
        setTitle("PetShop Manager • Sistema de Gerenciamento (MVP)");
        setSize(1200, 760);
        setMinimumSize(new Dimension(1024, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout(0, 12));
    }

    private void popularDadosIniciais() {
        Cliente c1 = sistema.cadastrarCliente("Ana Silva", "(34) 99999-1111", "ana@email.com", "Rua das Flores, 100");
        Cliente c2 = sistema.cadastrarCliente("Carlos Souza", "(34) 98888-2222", "carlos@email.com", "Av. João Naves, 450");

        Animal a1 = sistema.cadastrarAnimal("Thor", "Cachorro", "Golden Retriever", "Macho",
                LocalDate.of(2023, 5, 10), "Dócil, gosta de petiscos", c1.getIdCliente());
        Animal a2 = sistema.cadastrarAnimal("Mia", "Gato", "Siamês", "Fêmea",
                LocalDate.of(2024, 2, 18), "Arisca com secador", c2.getIdCliente());

        Servico s1 = sistema.cadastrarServico("Banho e Tosa", "Banho completo com hidratação e tosa higiênica", 85.00, 60);
        Servico s2 = sistema.cadastrarServico("Consulta Veterinária", "Avaliação clínica geral", 120.00, 40);

        sistema.realizarAgendamento(c1.getIdCliente(), a1.getIdAnimal(), s1.getIdServico(),
                LocalDate.now(), LocalTime.of(10, 0), "Trazer toalha própria");
        sistema.realizarAgendamento(c2.getIdCliente(), a2.getIdAnimal(), s2.getIdServico(),
                LocalDate.now(), LocalTime.of(14, 30), "Check-up anual");
    }

    private void montarInterface() {
        JPanel topoWrapper = new JPanel(new BorderLayout(0, 12));
        topoWrapper.setBackground(COR_FUNDO);
        topoWrapper.setBorder(new EmptyBorder(14, 18, 0, 18));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COR_PRIMARIA);
        header.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel titulo = new JLabel("🐾 Sistema de Gerenciamento para Pet Shop");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("MVP • Clientes, Animais, Serviços e Agenda Integrada");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(219, 234, 254));

        JPanel textosHeader = new JPanel(new GridLayout(2, 1, 0, 2));
        textosHeader.setOpaque(false);
        textosHeader.add(titulo);
        textosHeader.add(subtitulo);
        header.add(textosHeader, BorderLayout.WEST);

        JPanel painelCards = new JPanel(new GridLayout(1, 4, 12, 0));
        painelCards.setOpaque(false);

        lblTotalClientes = new JLabel("0");
        lblTotalAnimais = new JLabel("0");
        lblTotalServicos = new JLabel("0");
        lblTotalAgendamentos = new JLabel("0");

        painelCards.add(criarCardIndicador("Clientes Cadastrados", lblTotalClientes, COR_PRIMARIA));
        painelCards.add(criarCardIndicador("Animais Registrados", lblTotalAnimais, COR_SECUNDARIA));
        painelCards.add(criarCardIndicador("Serviços Disponíveis", lblTotalServicos, new Color(124, 58, 237)));
        painelCards.add(criarCardIndicador("Agendamentos Ativos", lblTotalAgendamentos, new Color(217, 119, 6)));

        topoWrapper.add(header, BorderLayout.NORTH);
        topoWrapper.add(painelCards, BorderLayout.SOUTH);
        add(topoWrapper, BorderLayout.NORTH);

        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Segoe UI", Font.BOLD, 13));
        abas.setBorder(new EmptyBorder(0, 18, 16, 18));

        abas.addTab("📅 Agendamentos (Atendente)", criarPainelAgendamentos());
        abas.addTab("🩺 Agenda do Profissional", criarPainelProfissional());
        abas.addTab("👤 Clientes", criarPainelClientes());
        abas.addTab("🐶 Animais", criarPainelAnimais());
        abas.addTab("✂️ Serviços", criarPainelServicos());

        add(abas, BorderLayout.CENTER);
    }

    private JPanel criarCardIndicador(String titulo, JLabel valorLabel, Color destaque) {
        JPanel card = new JPanel(new BorderLayout(0, 4));
        card.setBackground(COR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(12, 16, 12, 16)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTitulo.setForeground(new Color(100, 116, 139));

        valorLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valorLabel.setForeground(destaque);

        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);
        return card;
    }

    // ==================== ABA 1: AGENDAMENTOS (HU08, HU09, HU10, HU11) ====================
    private JPanel criarPainelAgendamentos() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = criarCardFormulario("Novo Agendamento (HU08)");
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = criarGbc();

        JTextField txtIdCliente = criarCampoTexto(7, 130);
        JTextField txtIdAnimal = criarCampoTexto(7, 130);
        JTextField txtIdServico = criarCampoTexto(7, 130);
        JTextField txtData = criarCampoTexto(11, 145);
        txtData.setText(LocalDate.now().toString());
        JTextField txtHora = criarCampoTexto(8, 130);
        txtHora.setText("15:00");
        JTextField txtObs = criarCampoTexto(40, 420);

        JButton btnAgendar = criarBotao("Agendar Horário", COR_PRIMARIA);

        gbc.gridy = 0;
        adicionarCampo(form, gbc, 0, "ID Cliente:", txtIdCliente, 1);
        adicionarCampo(form, gbc, 2, "ID Animal:", txtIdAnimal, 1);
        adicionarCampo(form, gbc, 4, "ID Serviço:", txtIdServico, 1);
        adicionarCampo(form, gbc, 6, "Data (AAAA-MM-DD):", txtData, 1);
        adicionarCampo(form, gbc, 8, "Hora (HH:MM):", txtHora, 1);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(criarLabel("Observações:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 7;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtObs, gbc);

        gbc.gridx = 8;
        gbc.gridwidth = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(btnAgendar, gbc);

        btnAgendar.addActionListener(e -> {
            try {
                int idCli = Integer.parseInt(txtIdCliente.getText().trim());
                int idAni = Integer.parseInt(txtIdAnimal.getText().trim());
                int idSer = Integer.parseInt(txtIdServico.getText().trim());
                LocalDate data = LocalDate.parse(txtData.getText().trim());
                LocalTime hora = LocalTime.parse(txtHora.getText().trim());

                sistema.realizarAgendamento(idCli, idAni, idSer, data, hora, txtObs.getText().trim());
                txtObs.setText("");
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Agendamento realizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                mostrarErro("Informe IDs numéricos válidos para Cliente, Animal e Serviço.");
            } catch (DateTimeParseException ex) {
                mostrarErro("Use o formato de data AAAA-MM-DD e hora HH:MM.");
            } catch (Exception ex) {
                mostrarErro(ex.getMessage());
            }
        });

        modelAgendamentos = criarModeloTabela("ID", "Data", "Horário", "Status", "Cliente", "Animal", "Serviço", "Observações");
        JTable tabela = estilizarTabela(new JTable(modelAgendamentos));

        JPanel barraAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        barraAcoes.setOpaque(false);

        JTextField txtFiltroData = criarCampoTexto(12, 150);
        JButton btnFiltrar = criarBotao("Filtrar Data (HU09)", COR_PRIMARIA);
        JButton btnLimparFiltro = criarBotao("Mostrar Todos", new Color(100, 116, 139));
        JButton btnAlterar = criarBotao("Alterar Selecionado (HU10)", new Color(217, 119, 6));
        JButton btnCancelar = criarBotao("Cancelar Selecionado (HU11)", COR_PERIGO);

        barraAcoes.add(criarLabel("Filtrar Data (AAAA-MM-DD):"));
        barraAcoes.add(txtFiltroData);
        barraAcoes.add(btnFiltrar);
        barraAcoes.add(btnLimparFiltro);
        barraAcoes.add(btnAlterar);
        barraAcoes.add(btnCancelar);

        btnFiltrar.addActionListener(e -> {
            try {
                String texto = txtFiltroData.getText().trim();
                LocalDate filtro = texto.isEmpty() ? null : LocalDate.parse(texto);
                carregarTabelaAgendamentos(sistema.consultarAgendamentos(filtro));
            } catch (DateTimeParseException ex) {
                mostrarErro("Data inválida. Use AAAA-MM-DD.");
            }
        });

        btnLimparFiltro.addActionListener(e -> {
            txtFiltroData.setText("");
            atualizarTudo();
        });

        btnAlterar.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) {
                mostrarErro("Selecione um agendamento na tabela para alterar.");
                return;
            }
            int idAg = (int) modelAgendamentos.getValueAt(row, 0);
            String novaDataStr = JOptionPane.showInputDialog(this, "Nova Data (AAAA-MM-DD):", modelAgendamentos.getValueAt(row, 1));
            if (novaDataStr == null) return;
            String novaHoraStr = JOptionPane.showInputDialog(this, "Novo Horário (HH:MM):", modelAgendamentos.getValueAt(row, 2));
            if (novaHoraStr == null) return;
            String novoServStr = JOptionPane.showInputDialog(this, "Novo ID de Serviço (deixe vazio para manter):", "");
            if (novoServStr == null) return;

            try {
                LocalDate novaData = LocalDate.parse(novaDataStr.trim());
                LocalTime novaHora = LocalTime.parse(novaHoraStr.trim());
                Integer idNovoServ = novoServStr.isBlank() ? null : Integer.parseInt(novoServStr.trim());

                boolean ok = sistema.alterarAgendamento(idAg, novaData, novaHora, idNovoServ);
                if (!ok) {
                    mostrarErro("Não foi possível alterar (agendamento cancelado ou serviço inexistente).");
                } else {
                    atualizarTudo();
                    JOptionPane.showMessageDialog(this, "Agendamento atualizado!");
                }
            } catch (Exception ex) {
                mostrarErro(ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) {
                mostrarErro("Selecione um agendamento na tabela para cancelar.");
                return;
            }
            int idAg = (int) modelAgendamentos.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Deseja realmente cancelar o agendamento #" + idAg + "?",
                    "Confirmar Cancelamento", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                sistema.cancelarAgendamento(idAg);
                atualizarTudo();
            }
        });

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setOpaque(false);
        centro.add(barraAcoes, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabela), BorderLayout.CENTER);

        painel.add(form, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    // ==================== ABA 2: AGENDA DO PROFISSIONAL (HU12) ====================
    private JPanel criarPainelProfissional() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topo = criarCardFormulario("Atendimentos Programados para o Profissional (HU12)");
        topo.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));

        JTextField txtDataProf = criarCampoTexto(13, 160);
        JButton btnBuscar = criarBotao("Consultar Agenda", COR_SECUNDARIA);
        JButton btnTodos = criarBotao("Todos os Ativos", new Color(100, 116, 139));

        topo.add(criarLabel("Data (AAAA-MM-DD):"));
        topo.add(txtDataProf);
        topo.add(btnBuscar);
        topo.add(btnTodos);

        modelProfissional = criarModeloTabela("ID", "Data", "Horário", "Animal", "Espécie/Raça", "Serviço", "Tutor", "Observações");
        JTable tabela = estilizarTabela(new JTable(modelProfissional));

        btnBuscar.addActionListener(e -> {
            try {
                String txt = txtDataProf.getText().trim();
                LocalDate filtro = txt.isEmpty() ? null : LocalDate.parse(txt);
                carregarTabelaProfissional(sistema.consultarAgendamentosProfissional(filtro));
            } catch (DateTimeParseException ex) {
                mostrarErro("Data inválida. Use AAAA-MM-DD.");
            }
        });

        btnTodos.addActionListener(e -> {
            txtDataProf.setText("");
            atualizarTudo();
        });

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    // ==================== ABA 3: CLIENTES (HU01, HU02, HU03) ====================
    private JPanel criarPainelClientes() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = criarCardFormulario("Cadastrar Cliente (HU01)");
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = criarGbc();

        JTextField txtNome = criarCampoTexto(18, 210);
        JTextField txtTelefone = criarCampoTexto(15, 175);
        JTextField txtEmail = criarCampoTexto(20, 230);
        JTextField txtEndereco = criarCampoTexto(24, 270);
        JButton btnSalvar = criarBotao("Cadastrar Cliente", COR_PRIMARIA);

        gbc.gridy = 0;
        adicionarCampo(form, gbc, 0, "Nome*:", txtNome, 1);
        adicionarCampo(form, gbc, 2, "Telefone*:", txtTelefone, 1);
        adicionarCampo(form, gbc, 4, "E-mail:", txtEmail, 1);
        adicionarCampo(form, gbc, 6, "Endereço:", txtEndereco, 1);

        gbc.gridx = 8;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(btnSalvar, gbc);

        btnSalvar.addActionListener(e -> {
            try {
                sistema.cadastrarCliente(txtNome.getText(), txtTelefone.getText(), txtEmail.getText(), txtEndereco.getText());
                txtNome.setText(""); txtTelefone.setText(""); txtEmail.setText(""); txtEndereco.setText("");
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");
            } catch (Exception ex) {
                mostrarErro(ex.getMessage());
            }
        });

        modelClientes = criarModeloTabela("ID", "Nome", "Telefone", "E-mail", "Endereço", "Qtd. Animais");
        JTable tabela = estilizarTabela(new JTable(modelClientes));

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        barra.setOpaque(false);
        JTextField txtBusca = criarCampoTexto(24, 280);
        JButton btnBuscar = criarBotao("Buscar (HU02)", COR_PRIMARIA);
        JButton btnEditar = criarBotao("Editar Selecionado (HU03)", new Color(217, 119, 6));

        barra.add(criarLabel("Buscar por nome ou telefone:"));
        barra.add(txtBusca);
        barra.add(btnBuscar);
        barra.add(btnEditar);

        btnBuscar.addActionListener(e -> carregarTabelaClientes(sistema.consultarClientes(txtBusca.getText())));

        btnEditar.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) {
                mostrarErro("Selecione um cliente na tabela para editar.");
                return;
            }
            int id = (int) modelClientes.getValueAt(row, 0);
            String nome = JOptionPane.showInputDialog(this, "Nome:", modelClientes.getValueAt(row, 1));
            if (nome == null) return;
            String tel = JOptionPane.showInputDialog(this, "Telefone:", modelClientes.getValueAt(row, 2));
            if (tel == null) return;
            String email = JOptionPane.showInputDialog(this, "E-mail:", modelClientes.getValueAt(row, 3));
            if (email == null) return;
            String end = JOptionPane.showInputDialog(this, "Endereço:", modelClientes.getValueAt(row, 4));
            if (end == null) return;

            sistema.alterarCliente(id, nome, tel, email, end);
            atualizarTudo();
        });

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setOpaque(false);
        centro.add(barra, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabela), BorderLayout.CENTER);

        painel.add(form, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    // ==================== ABA 4: ANIMAIS (HU04, HU05) ====================
    private JPanel criarPainelAnimais() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = criarCardFormulario("Cadastrar Animal Vinculado ao Cliente (HU04)");
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = criarGbc();

        JTextField txtNome = criarCampoTexto(16, 190);
        JTextField txtEspecie = criarCampoTexto(14, 170);
        JTextField txtRaca = criarCampoTexto(16, 190);
        JComboBox<String> cbSexo = new JComboBox<>(new String[]{"Macho", "Fêmea"});
        cbSexo.setPreferredSize(new Dimension(130, 32));
        cbSexo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTextField txtNasc = criarCampoTexto(12, 150);
        txtNasc.setText("2024-01-01");
        JTextField txtIdCliente = criarCampoTexto(8, 120);
        JTextField txtObs = criarCampoTexto(28, 320);
        JButton btnSalvar = criarBotao("Cadastrar Animal", COR_SECUNDARIA);

        gbc.gridy = 0;
        adicionarCampo(form, gbc, 0, "Nome*:", txtNome, 1);
        adicionarCampo(form, gbc, 2, "Espécie*:", txtEspecie, 1);
        adicionarCampo(form, gbc, 4, "Raça:", txtRaca, 1);
        adicionarCampo(form, gbc, 6, "Sexo:", cbSexo, 1);

        gbc.gridy = 1;
        adicionarCampo(form, gbc, 0, "Nasc (AAAA-MM-DD):", txtNasc, 1);
        adicionarCampo(form, gbc, 2, "ID Tutor*:", txtIdCliente, 1);
        adicionarCampo(form, gbc, 4, "Observações:", txtObs, 3);

        gbc.gridx = 7;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(btnSalvar, gbc);

        btnSalvar.addActionListener(e -> {
            try {
                int idTutor = Integer.parseInt(txtIdCliente.getText().trim());
                LocalDate nasc = LocalDate.parse(txtNasc.getText().trim());
                sistema.cadastrarAnimal(txtNome.getText(), txtEspecie.getText(), txtRaca.getText(),
                        (String) cbSexo.getSelectedItem(), nasc, txtObs.getText(), idTutor);
                txtNome.setText(""); txtEspecie.setText(""); txtRaca.setText(""); txtObs.setText("");
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Animal cadastrado com sucesso!");
            } catch (NumberFormatException ex) {
                mostrarErro("Informe um ID numérico válido para o cliente tutor.");
            } catch (DateTimeParseException ex) {
                mostrarErro("Data de nascimento inválida. Use AAAA-MM-DD.");
            } catch (Exception ex) {
                mostrarErro(ex.getMessage());
            }
        });

        modelAnimais = criarModeloTabela("ID", "Nome", "Espécie", "Raça", "Sexo", "Nascimento", "Tutor Responsável", "Observações");
        JTable tabela = estilizarTabela(new JTable(modelAnimais));

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        barra.setOpaque(false);
        JTextField txtBusca = criarCampoTexto(24, 280);
        JButton btnBuscar = criarBotao("Consultar Animal (HU05)", COR_PRIMARIA);
        barra.add(criarLabel("Buscar por animal, espécie ou tutor:"));
        barra.add(txtBusca);
        barra.add(btnBuscar);

        btnBuscar.addActionListener(e -> carregarTabelaAnimais(sistema.consultarAnimais(txtBusca.getText())));

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setOpaque(false);
        centro.add(barra, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabela), BorderLayout.CENTER);

        painel.add(form, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    // ==================== ABA 5: SERVIÇOS (HU06, HU07) ====================
    private JPanel criarPainelServicos() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = criarCardFormulario("Cadastrar Serviço (HU06)");
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = criarGbc();

        JTextField txtNome = criarCampoTexto(18, 210);
        JTextField txtPreco = criarCampoTexto(10, 140);
        JTextField txtDuracao = criarCampoTexto(9, 130);
        JTextField txtDescricao = criarCampoTexto(28, 320);
        JButton btnSalvar = criarBotao("Cadastrar Serviço", COR_PRIMARIA);

        gbc.gridy = 0;
        adicionarCampo(form, gbc, 0, "Nome*:", txtNome, 1);
        adicionarCampo(form, gbc, 2, "Preço (R$)*:", txtPreco, 1);
        adicionarCampo(form, gbc, 4, "Duração (min)*:", txtDuracao, 1);
        adicionarCampo(form, gbc, 6, "Descrição:", txtDescricao, 1);

        gbc.gridx = 8;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(btnSalvar, gbc);

        btnSalvar.addActionListener(e -> {
            try {
                double preco = Double.parseDouble(txtPreco.getText().replace(",", ".").trim());
                int duracao = Integer.parseInt(txtDuracao.getText().trim());
                sistema.cadastrarServico(txtNome.getText(), txtDescricao.getText(), preco, duracao);
                txtNome.setText(""); txtPreco.setText(""); txtDuracao.setText(""); txtDescricao.setText("");
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Serviço cadastrado com sucesso!");
            } catch (NumberFormatException ex) {
                mostrarErro("Informe valores numéricos válidos para preço e duração.");
            } catch (Exception ex) {
                mostrarErro(ex.getMessage());
            }
        });

        modelServicos = criarModeloTabela("ID", "Serviço", "Descrição", "Preço (R$)", "Duração (min)");
        JTable tabela = estilizarTabela(new JTable(modelServicos));

        painel.add(form, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    // ==================== ATUALIZAÇÃO DE DADOS ====================
    private void atualizarTudo() {
        List<Cliente> clientes = sistema.consultarClientes(null);
        List<Animal> animais = sistema.consultarAnimais(null);
        List<Servico> servicos = sistema.consultarServicos();
        List<Agendamento> agendamentos = sistema.consultarAgendamentos(null);
        List<Agendamento> ativos = sistema.consultarAgendamentosProfissional(null);

        lblTotalClientes.setText(String.valueOf(clientes.size()));
        lblTotalAnimais.setText(String.valueOf(animais.size()));
        lblTotalServicos.setText(String.valueOf(servicos.size()));
        lblTotalAgendamentos.setText(String.valueOf(ativos.size()));

        carregarTabelaClientes(clientes);
        carregarTabelaAnimais(animais);
        carregarTabelaServicos(servicos);
        carregarTabelaAgendamentos(agendamentos);
        carregarTabelaProfissional(ativos);
    }

    private void carregarTabelaClientes(List<Cliente> lista) {
        modelClientes.setRowCount(0);
        for (Cliente c : lista) {
            modelClientes.addRow(new Object[]{
                    c.getIdCliente(), c.getNome(), c.getTelefone(), c.getEmail(), c.getEndereco(), c.getAnimais().size()
            });
        }
    }

    private void carregarTabelaAnimais(List<Animal> lista) {
        modelAnimais.setRowCount(0);
        for (Animal a : lista) {
            modelAnimais.addRow(new Object[]{
                    a.getIdAnimal(), a.getNome(), a.getEspecie(), a.getRaca(), a.getSexo(),
                    a.getDataNascimento(), a.getCliente().getNome(), a.getObservacoes()
            });
        }
    }

    private void carregarTabelaServicos(List<Servico> lista) {
        modelServicos.setRowCount(0);
        for (Servico s : lista) {
            modelServicos.addRow(new Object[]{
                    s.getIdServico(), s.getNome(), s.getDescricao(), String.format("R$ %.2f", s.getPreco()), s.getDuracaoMinutos() + " min"
            });
        }
    }

    private void carregarTabelaAgendamentos(List<Agendamento> lista) {
        modelAgendamentos.setRowCount(0);
        for (Agendamento ag : lista) {
            modelAgendamentos.addRow(new Object[]{
                    ag.getIdAgendamento(), ag.getData(), ag.getHorario(), ag.getStatus(),
                    ag.getCliente().getNome(), ag.getAnimal().getNome(), ag.getServico().getNome(), ag.getObservacoes()
            });
        }
    }

    private void carregarTabelaProfissional(List<Agendamento> lista) {
        modelProfissional.setRowCount(0);
        for (Agendamento ag : lista) {
            modelProfissional.addRow(new Object[]{
                    ag.getIdAgendamento(), ag.getData(), ag.getHorario(), ag.getAnimal().getNome(),
                    ag.getAnimal().getEspecie() + " / " + ag.getAnimal().getRaca(),
                    ag.getServico().getNome(), ag.getCliente().getNome(), ag.getObservacoes()
            });
        }
    }

    // ==================== HELPERS DE UI ====================
    private JPanel criarCardFormulario(String titulo) {
        JPanel card = new JPanel();
        card.setBackground(COR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COR_BORDA, 1, true), " " + titulo + " "),
                new EmptyBorder(10, 14, 12, 14)
        ));
        return card;
    }

    private GridBagConstraints criarGbc() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        return gbc;
    }

    private JLabel criarLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(COR_TEXTO);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lbl;
    }

    private JTextField criarCampoTexto(int colunas, int larguraMinima) {
        JTextField campo = new JTextField(colunas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setMinimumSize(new Dimension(larguraMinima, 32));
        campo.setPreferredSize(new Dimension(larguraMinima, 32));
        return campo;
    }

    private void adicionarCampo(JPanel panel, GridBagConstraints gbc, int col, String label, JComponent comp, int spanComp) {
        gbc.gridx = col;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(criarLabel(label), gbc);

        gbc.gridx = col + 1;
        gbc.gridwidth = spanComp;
        gbc.weightx = (spanComp > 1) ? 1.0 : 0.1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comp, gbc);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width + 16, 34));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private DefaultTableModel criarModeloTabela(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable estilizarTabela(JTable tabela) {
        tabela.setRowHeight(28);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(new Color(241, 245, 249));
        tabela.setSelectionBackground(new Color(219, 234, 254));
        tabela.setSelectionForeground(COR_TEXTO);
        return tabela;
    }

    private void mostrarErro(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}