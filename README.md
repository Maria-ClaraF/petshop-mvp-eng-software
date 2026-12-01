# SISTEMA DE GERENCIAMENTO PARA PET SHOP (MVP)
### Engenharia de Software — FACOM / UFU

---

## 1. FUNCIONALIDADES IMPLEMENTADAS (HISTÓRIAS DE USUÁRIO)

- **Gerenciamento de Clientes:** Cadastro (HU01), consulta por nome ou telefone (HU02) e alteração de dados (HU03).

- **Gerenciamento de Animais:** Cadastro vinculado a um cliente responsável (HU04) e consulta por nome, espécie ou tutor (HU05).

- **Gerenciamento de Serviços:** Cadastro (HU06) e consulta de serviços com preço e duração (HU07).

- **Gerenciamento de Agendamentos:** Criação de agendamentos com verificação de disponibilidade de horário e vínculo cliente-animal (HU08), consulta com filtro por data (HU09), alteração de data/horário/serviço (HU10), cancelamento com liberação do horário (HU11) e consulta dedicada para o profissional (HU12).

---
```
## 2. HIERARQUIA DE PACOTES E ARQUIVOS

petshop-mvp/
│
├── .gitignore
├── README.md
└── src/
    └── br/
        └── ufu/
            └── facom/
                └── petshop/
                    │
                    ├── app/
                    │   └── Main.java
                    │
                    ├── model/
                    │   ├── Agendamento.java
                    │   ├── Animal.java
                    │   ├── Cliente.java
                    │   ├── Servico.java
                    │   └── StatusAgendamento.java
                    │
                    ├── service/
                    │   └── SistemaPetShopService.java
                    │
                    └── ui/
                        └── PetShopFrame.java
```
---

## 3. COMO COMPILAR E EXECUTAR

**Pré-requisito:** Java JDK 11 ou superior instalado.

No terminal (PowerShell ou Bash), dentro da pasta raiz do projeto:

**1. Compilar:**

javac -d out -sourcepath src src/br/ufu/facom/petshop/app/Main.java

**2. Executar:**

java -cp out br.ufu.facom.petshop.app.Main

**Observação:** Ao iniciar, o sistema já carrega 2 clientes (ID 1 e 2), 2 animais (ID 1 e 2), 2 serviços (ID 1 e 2) e 2 agendamentos iniciais para facilitar os testes.

---

## 4. ROTEIRO DE TESTES E DADOS DE EXEMPLO

Siga os cenários abaixo na interface gráfica para validar tudo.

### 4.1 CLIENTES (HU01, HU02, HU03)

**Cadastro de cliente**

Cadastre um cliente com nome e telefone preenchidos:

- Nome*: Beatriz Oliveira
- Telefone*: (34) 99777-3344
- E-mail: beatriz@email.com
- Endereço: Rua Ceara, 215

Veja o card de clientes subir de 2 para 3.

**Erro/Validação**

Tente cadastrar deixando Nome* ou Telefone* em branco — deve exibir aviso de campos obrigatórios.

**Consulta e edição**

Busque por Beatriz ou 99777 e clique em Mostrar/Buscar; selecione uma linha e teste Editar Selecionado alterando telefone ou endereço.

### 4.2 ANIMAIS (HU04, HU05)

**Cadastro de animal**

Cadastre um animal vinculado ao ID Tutor* = 3:

- Nome*: Pipoca
- Espécie*: Cachorro
- Raça: Poodle
- Sexo: Fêmea
- Nasc (AAAA-MM-DD): 2022-09-14
- ID Tutor*: 3
- Observações: Alergia a perfume forte

Veja o card de animais subir e a Qtd. Animais do cliente 3 ir para 1.

**Erro/Validação**

Tente cadastrar com ID Tutor* = 99 (inexistente) para testar o bloqueio sem cliente responsável.

**Consulta**

Consulte por espécie (Cachorro), nome (Pipoca) ou tutor (Beatriz).

### 4.3 SERVIÇOS (HU06, HU07)

**Cadastro de serviço**

Cadastre um serviço:

- Nome*: Vacinacao V10
- Preco (R$)*: 95.00
- Duracao (min)*: 20
- Descricao: Vacina polivalente

Veja o card de serviços subir.

**Erro/Validação**

Teste preço negativo ou duração 0 para verificar a validação.

### 4.4 AGENDAMENTOS, CONFLITOS E PROFISSIONAL (HU08 A HU12)

**Criação de agendamento**

Crie um agendamento válido:

- ID Cliente: 3
- ID Animal: 3
- ID Servico: 1
- Data (AAAA-MM-DD): 2026-12-01
- Hora (HH:MM): 09:00

**Conflito de horário**

Tente agendar novamente em 2026-12-01 às 09:00 — deve bloquear com mensagem de horário já ocupado.

**Vínculo animal/cliente**

Tente agendar com ID Cliente: 1 e ID Animal: 3 (que é da cliente 3) — deve bloquear.

**Filtro (HU09)**

Filtre por 2026-12-01 e depois clique em Mostrar Todos.

**Alteração (HU10)**

Selecione o agendamento e altere o horário para 11:30 e serviço para 2 (testando também tentar mover para um horário já ocupado, como 10:00 no dia de hoje).

**Cancelamento (HU11) e Visão do Profissional (HU12)**

Vá na aba Agenda do Profissional e veja que apenas agendamentos AGENDADO aparecem; volte em Agendamentos, cancele um agendamento e confirme que o status vira CANCELADO, o card de ativos diminui e ele deixa de aparecer na agenda do profissional.
