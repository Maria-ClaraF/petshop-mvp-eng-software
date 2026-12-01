====================================================================

SISTEMA DE GERENCIAMENTO PARA PET SHOP (MVP)

Engenharia de Software - FACOM / UFU

====================================================================



1. FUNCIONALIDADES IMPLEMENTADAS (HISTORIAS DE USUARIO)

--------------------------------------------------------------------

- Gerenciamento de Clientes: Cadastro (HU01), consulta por nome ou

  telefone (HU02) e alteracao de dados (HU03).

- Gerenciamento de Animais: Cadastro vinculado a um cliente

  responsavel (HU04) e consulta por nome, especie ou tutor (HU05).

- Gerenciamento de Servicos: Cadastro (HU06) e consulta de servicos

  com preco e duracao (HU07).

- Gerenciamento de Agendamentos: Criacao de agendamentos com

  verificacao de disponibilidade de horario e vinculo cliente-animal

  (HU08), consulta com filtro por data (HU09), alteracao de

  data/horario/servico (HU10), cancelamento com liberacao do

  horario (HU11) e consulta dedicada para o profissional (HU12).



2. HIERARQUIA DE PACOTES E ARQUIVOS

--------------------------------------------------------------------

petshop-mvp/

├── .gitignore

├── README.md

└── src/

    └── br/

        └── ufu/

            └── facom/

                └── petshop/

                    ├── app/

                    │   └── Main.java

                    ├── model/

                    │   ├── Agendamento.java

                    │   ├── Animal.java

                    │   ├── Cliente.java

                    │   ├── Servico.java

                    │   └── StatusAgendamento.java

                    ├── service/

                    │   └── SistemaPetShopService.java

                    └── ui/

                        └── PetShopFrame.java



3. COMO COMPILAR E EXECUTAR

--------------------------------------------------------------------

Pre-requisito: Java JDK 11 ou superior instalado.



No terminal (PowerShell ou Bash), dentro da pasta raiz do projeto:



1) Compilar:

   javac -d out -sourcepath src src/br/ufu/facom/petshop/app/Main.java



2) Executar:

   java -cp out br.ufu.facom.petshop.app.Main



Observacao: Ao iniciar, o sistema ja carrega 2 clientes (ID 1 e 2),

2 animais (ID 1 e 2), 2 servicos (ID 1 e 2) e 2 agendamentos

iniciais para facilitar os testes.



4. ROTEIRO DE TESTES E DADOS DE EXEMPLO

--------------------------------------------------------------------

Siga os cenarios abaixo na interface grafica para validar tudo:



1. Clientes (HU01, HU02, HU03):

   - Cadastre um cliente com nome e telefone preenchidos:

     Nome*: Beatriz Oliveira

     Telefone*: (34) 99777-3344

     E-mail: beatriz@email.com

     Endereco: Rua Ceara, 215

     Veja o card de clientes subir de 2 para 3.

   - Erro/Validacao: tente cadastrar deixando Nome* ou Telefone* em

     branco — deve exibir aviso de campos obrigatorios.

   - Busque por Beatriz ou 99777 e clique em Mostrar/Buscar;

     selecione uma linha e teste Editar Selecionado alterando

     telefone ou endereco.



2. Animais (HU04, HU05):

   - Cadastre um animal vinculado ao ID Tutor* = 3:

     Nome*: Pipoca

     Especie*: Cachorro

     Raca: Poodle

     Sexo: Femea

     Nasc (AAAA-MM-DD): 2022-09-14

     ID Tutor*: 3

     Observacoes: Alergia a perfume forte

     Veja o card de animais subir e a Qtd. Animais do cliente 3 ir

     para 1.

   - Erro/Validacao: tente cadastrar com ID Tutor* = 99

     (inexistente) para testar o bloqueio sem cliente responsavel.

   - Consulte por especie (Cachorro), nome (Pipoca) ou tutor

     (Beatriz).



3. Servicos (HU06, HU07):

   - Cadastre um servico:

     Nome*: Vacinacao V10

     Preco (R$)*: 95.00

     Duracao (min)*: 20

     Descricao: Vacina polivalente

     Veja o card de servicos subir.

   - Erro/Validacao: teste preco negativo ou duracao 0 para

     verificar a validacao.



4. Agendamentos, Conflitos e Profissional (HU08 a HU12):

   - Crie um agendamento valido:

     ID Cliente: 3

     ID Animal: 3

     ID Servico: 1

     Data (AAAA-MM-DD): 2026-12-01

     Hora (HH:MM): 09:00

   - Conflito de horario: tente agendar novamente em 2026-12-01 as

     09:00 — deve bloquear com mensagem de horario ja ocupado.

   - Vinculo animal/cliente: tente agendar com ID Cliente: 1 e

     ID Animal: 3 (que e da cliente 3) — deve bloquear.

   - Filtro (HU09): filtre por 2026-12-01 e depois clique em

     Mostrar Todos.

   - Alterar (HU10): selecione o agendamento e altere o horario para

     11:30 e servico para 2 (testando tambem tentar mover para um

     horario ja ocupado, como 10:00 no dia de hoje).

   - Cancelar (HU11) e Visao do Profissional (HU12): va na aba

     Agenda do Profissional e veja que apenas agendamentos AGENDADO

     aparecem; volte em Agendamentos, cancele um agendamento e

     confirme que o status vira CANCELADO, o card de ativos diminui e

     ele deixa de aparecer na agenda do profissional.
