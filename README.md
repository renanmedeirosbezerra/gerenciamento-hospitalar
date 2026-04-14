# Gerenciamento Hospitalar API

API RESTful desenvolvida para **agendar consultas**, **agendar procedimentos**, **realizar consultas** e **autenticação JWT**.  
Construída com **Spring Boot**, com padrão REST e incluindo documentação **Postman**.

---

## 🧭 Índice

- [Sobre](#-sobre)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias](#-tecnologias)
- [Execução](#-execução)
- [Autenticação](#-autenticação)
- [Endpoints](#-endpoints)
---

## 🧩 Sobre

O **Gerenciamento Hospitalar API** é uma aplicação que oferece suporte a clínicas para exames laboratoriais e agendamento de procedimentos clinicos de baixo a alto grau de urgência, além do controle de paciente e médicos.

A aplicação também gerencia **usuários com diferentes permissões (PACIENTE, MEDICO e ADMIN)**, incluindo:
- Criação e autenticação de usuários, pacientes e médicos.
- Promoção de roles MEDICO, PACIENTE e ADMIN.
- Controle de acesso por meio de tokens **JWT**.

---

## 🚀 Funcionalidades

- Autenticação e autorização via JWT.
- CRUD completo de usuários, médicos, pacientes, sintomas, doenças, procedimentos.
- Agendamento de consultas e procedimentos.
- Documentação dos endpoints com Postman.
- Endpoints seguros e segregados por roles (`MEDICO`, `PACIENTE`, `ADMIN`).
- Padrão consistente de respostas e tratamento de exceções.

---

## 🛠️ Tecnologias

| Tecnologia                    | Descrição                       |
|-------------------------------|---------------------------------|
| **Java 21**                   | Linguagem base da aplicação     |
| **Spring Boot**               | Framework principal             |
| **Keycloak + OAuth2T**        | Autenticação e autorização      |
| **Spring Data JPA**           | Persistência de dados           |
| **Hibernate Validator**       | Validação de requisições        |
| **Maven**                     | Gerenciador de dependências     |
| **RabbitMQ 4.2.0-management** | Broker de mensagens assíncronas |
| **Spring Mail e Sendgrid**    | Envio de email automáticos      |

---
## ⚙️ Execução
### **1. Clonar o repositório**
```bash
git clone https://git.gft.com/rnzr/gerenciamento-hospitalar.git
```
### **2. Configurar o ambiente**
Você encontra as configurações gerais das aplicações em `application.properties`, ajuste conforme suas necessidades e preferências. Para iniciar a aplicação, basta realizar o seguinte comando, e todos os containers necessários serão gerados:

```bash
docker-compose up -d
```
- Você pode checar a interface gráfica do RabbitMQ pelo link a seguir, utilizando como username e password `guest`, conforme configurado no `application.properties`. Nesta aplicação foi utilizado Dead-Letter-Queue, fique atendo aos logs para acompanhar o envio de mensagens:
```
http://localhost:15672 
```
### **3. Keycloak**

- Você também pode acessar a interface gráfica do Keycloak pelo url abaixo. Atenção, este projeto sobe automaticamente um realm do Keycloak com as configurações necessárias. Portanto, é esperado que esse processo de importação demore um pouco na primeira vez, e até sua finalização não será possível utilizar a aplicação

```
http://localhost:8000
```
- Junto com o realm e o client do Keycloak também é gerado automaticamente uma conta ADMIN, para permitir que após o cadastro de novos usuários seja possível atribuir novas roles. Para acesso a essa conta, utilize as seguintes informações no endpoint de login:

```
{
    "email": "admin@admin.com",
    "password": "admin123
}
```
### **4. Uso e Teste**

- Para fim de facilitar o teste dos endpoints, não foi aplicado validação de CPF ou verificação de email único. Como a aplicação permite o envio de emails e pensando que o usuário que está testando não dispõe de várias contas, é permitido o cadastro de email repetido. Além do mais, os bancos de dados de procedimentos, sintomas e doenças já foram populados para facilitar o uso, você pode checar todas as relações no endpoint de Buscar todas as doenças (GET - `/api/doencas`)

### **4. Endpoint Atender Consulta**

- Este endpoint permite o paciente antender uma consulta agendada, informando os sintomas e recebendo as possíveis doenças associadas e procedimentos indicados. Para gerar o pedido dos procedimentos é necessário passar as credenciais do médico responsável pela consulta. Deve realizar o login do médico, e passar o token gerado no header `X-Medico-Token`. Que será posteriormente utilizado para verificar as credenciais do médico conforme o fluxo, comparando o email do médico cadastrado na clínica com o informado no usuário do keycloak.
---

## 🔑 Autenticação

A API utiliza **JWT Bearer Tokens**.  
Para acessar os endpoints protegidos, é necessário autenticar-se e enviar o token retornado no header:

```
Authorization: Bearer {token}
```

---

## 🌐 Endpoints

### 🔹 Autenticação

| Método   | Endpoint                       | Descrição                                                                         |
|----------|--------------------------------|-----------------------------------------------------------------------------------|
| **POST** | `/api/auth/users`              | Cria novo usuário                                                                 | PÚBLICO      |
| **POST** | `/api/auth/login`              | Autentica usuário e retorna token JWT.                                            | MEDICO / PACIENTE / ADMIN |
| **POST** | `/api/auth/users/{{id}}/roles` | Atribui ou promove uma role ao usuário especificado (ex: MEDICO, PACIENTE, ADMIN). | ADMIN        |
| **GET**  | `/api/auth`                    | Busca todos os usuários criados no sistema.                                       | ADMIN        |
| **PUT**  | `/api/auth/{{id}}`             | Busca usuário cadastrado no sistema por meio do id.                               | ADMIN        |

---

### 🔹 Sintomas e Doenças

Sintomas

| Método   | Endpoint               | Descrição                             | Permissão    |
|----------|------------------------|---------------------------------------|--------------|
| **POST** | `/api/sintomas`        | Cria novo sintoma                      | MEDICO / PACIENTE / ADMIN |
| **GET**  | `/api/sintomas/{id}` | Busca sintoma pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **PUT**  | `/api/sintomas/{id}` | Atualiza sintoma existente pelo Id     | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/sintomas/{id}` | Deleta sintoma pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **GET**  | `/api/sintomas`        | Lista todos os sintomas cadastrados    | MEDICO / PACIENTE / ADMIN |

Doenças

| Método   | Endpoint               | Descrição                             | Permissão    |
|----------|------------------------|---------------------------------------|--------------|
| **POST** | `/api/doencas`        | Cria nova doença                      | | MEDICO / ADMIN |
| **GET**  | `/api/doencas/{id}` | Busca doença pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **PUT**  | `/api/doencas/{id}` | Atualiza doença existente pelo Id     | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/doencas/{id}` | Deleta doença pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **GET**  | `/api/doencas`        | Lista todas as doenças cadastradas    | MEDICO / PACIENTE / ADMIN |

Relacionamentos

| Método   | Endpoint                          | Descrição                                         | Permissão    |
|----------|-----------------------------------|---------------------------------------------------|--------------|
| **POST** | `/api/doencas/sintomas` | Associa sintoma a doença                           | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/doencas/sintomas` | Remove associação entre sintoma e doença          | MEDICO / PACIENTE / ADMIN |
| **POST** | `/api/doencas//procedimentos` | Associa procedimento a doença                     | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/doencas//procedimentos` | Remove associação entre procedimento e doença          | MEDICO / PACIENTE / ADMIN |

---

### 🔹 Procedimentos

| Método   | Endpoint                                | Descrição                             | Permissão    |
|----------|-----------------------------------------|---------------------------------------|--------------|
| **POST** | `/api/procedimentos/gerenciamento/novo_procedimento`     | Cria novo procedimento                      | | MEDICO / ADMIN |
| **GET**  | `/api/procedimentos/gerenciamento/{id}`               | Busca procedimento pelo Id                  | MEDICO / ADMIN |
| **DELETE** | `/api/procedimentos/gerenciamento/{id}` | Deleta procedimento pelo Id                  | MEDICO / ADMIN |
| **GET**  | `/api/procedimentos/gerenciamento`      | Lista todos os procedimentos cadastrados    | MEDICO / ADMIN |

---

### 🔹 Agendamentos

Pacientes

| Método     | Endpoint                                | Descrição                             | Permissão                 |
|------------|-----------------------------------------|---------------------------------------|---------------------------|
| **POST**   | `/api/pacientes`                        | Cria novo paciente                      |                           | MEDICO / PACIENTE / ADMIN |
| **GET**    | `/api/pacientes/{id}`               | Busca paciente pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **PUT**    | `/api/pacientes/{id}`               | Atualiza paciente existente pelo Id     | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/pacientes/{id}` | Deleta paciente pelo Id                  | MEDICO / PACIENTE / ADMIN |
| **GET**    | `/api/pacientes`                        | Lista todos os pacientes cadastrados    | MEDICO / PACIENTE / ADMIN |

Procedimentos

| Método     | Endpoint                                         | Descrição                                | Permissão                 |
|------------|--------------------------------------------------|------------------------------------------|---------------------------|
| **POST**   | `/agendamento/cadastro/procedimento`             | Cria novo procedimento                   | MEDICO / PACIENTE / ADMIN |
| **GET**    | `/api/agendamento/pesquisar/{cpf}/procedimentos` | Busca procedimento pelo CPF              | MEDICO / PACIENTE / ADMIN |
| **PUT**    | `/api/agendamento/alterar/{id}/procedimento`     | Atualiza procedimento existente pelo Id  | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/agendamento/deletar/{id}/procedimento`     | Deleta procedimento pelo Id              | MEDICO / PACIENTE / ADMIN |
| **GET**    | `/api/procedimentos`                             | Lista todos os procedimentos cadastrados | MEDICO / PACIENTE / ADMIN |
| **POST**   | `/api/agendamento/marcar`                        | Agenda a consulta/procedimento           | MEDICO / PACIENTE / ADMIN |

Clinica

| Método   | Endpoint                                | Descrição                          | Permissão  |
|----------|-----------------------------------------|------------------------------------|------------|
| **POST** | `/api/agendamento/cadastro/consulta`                        | Cria nova consulta                  | MEDICO / PACIENTE / ADMIN |
| **GET**  | `/api/agendamento/pesquisar/{cpf}/consultas`               | Busca consulta pelo CPF             | MEDICO / PACIENTE / ADMIN |
| **PUT**  | `/api/agendamento/alterar/{id}/consultas`               | Atualiza consulta existente pelo Id | MEDICO / PACIENTE / ADMIN |
| **DELETE** | `/api/agendamento/deletar/{id}/}consultas` | Deleta consulta pelo Id             | MEDICO / PACIENTE / ADMIN |

---

### 🔹 Clinica

Médicos

| Método     | Endpoint                                         | Descrição                                            | Permissão     |
|------------|--------------------------------------------------|------------------------------------------------------|---------------|
| **POST**   | `/api/clinica/medicos`                           | Cria novo médico                                     | ADMIN |
| **GET**    | `/api/clinica/medicos/{id}`                      | Busca médico pelo Id                                 | MEDICO / ADMIN |
| **PUT**    | `/api/clinica/medicos/{id}`                      | Atualiza médico existente pelo Id                    | MEDICO / ADMIN |
| **DELETE** | `/api/clinica/medicos/{id}`                      | Deleta médico pelo Id                                | MEDICO / ADMIN         |
| **GET**    | `/api/clinica/medicos`                           | Lista todos os médicos cadastrados                   | ADMIN |
| **GET**    | `/api/clinica/medicos/consultas/{especialidade}` | Lista todos os médicos cadastrados por especialidade | MEDICO / ADMIN |

Consultas

| Método   | Endpoint                                | Descrição                      | Permissão    |
|----------|-----------------------------------------|--------------------------------|--------------|
| **POST** | `/api/clinica/consulta/atenderConsulta`                        | Cria o atendimento da consulta |  MEDICO / ADMIN |

---