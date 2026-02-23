# 💰 DevBank

Sistema bancário desenvolvido em Java utilizando JPA + Hibernate + MySQL.

Projeto criado com foco em prática de arquitetura em camadas, modelagem de banco de dados e boas práticas de persistência.

---

## 📌 Funcionalidades

- Cadastro de clientes
- Criação de contas (Corrente e Poupança)
- Depósito
- Saque
- Transferência entre contas
- Extrato de transações
- Controle de saldo
- Herança JOINED para tipos de transação

---

## 🏗 Arquitetura

O projeto foi estruturado seguindo separação em camadas:

model → Entidades JPA

dao → Camada de persistência

service → Regras de negócio

util → Configuração JPA

application → Classe Main para testes


### Padrões utilizados

- DAO Genérico (GenericDAO<T>)
- Herança com @Inheritance(strategy = JOINED)
- Enum persistido como STRING
- Foreign Keys nomeadas explicitamente
- Controle manual de transação (RESOURCE_LOCAL)

---

## 🗄 Modelagem do Banco

Relacionamentos principais:

- Cliente 1:N Conta
- Conta 1:N Transacao
- Transacao (classe abstrata)
    - Deposito
    - Saque
    - Transferencia

---

## 🛠 Tecnologias

- Java 17
- JPA 2.2
- Hibernate 5.6
- MySQL 8
- Maven

---

## ⚙ Configuração

Criar banco no MySQL:

```sql
CREATE DATABASE devbank;
```

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com objetivo educacional para consolidar conhecimentos em:

Persistência com JPA

Hibernate

Modelagem relacional

Arquitetura backend

Organização de projeto Maven

## 👨‍💻 Autor

João Victor Freitas da Silva
Estudante de Desenvolvimento Backend Java
