# Baozi Store API 🥟

API REST para gerenciamento de clientes, produtos e pedidos de uma loja, desenvolvida como projeto prático de back-end durante a graduação em Análise e Desenvolvimento de Sistemas (Uninter).

## Sobre o projeto

A Baozi Store API simula o sistema de uma loja e permite cadastrar, consultar, atualizar e remover clientes, produtos e pedidos por meio de endpoints REST. O projeto foi construído para praticar os fundamentos do desenvolvimento back-end com Java: arquitetura em camadas, persistência de dados e operações CRUD.

## Tecnologias utilizadas

- **Java** — linguagem principal
- **Spring Boot** — framework para criação da API
- **Spring Data JPA** — persistência e acesso a dados
- **Banco de dados H2** — banco em memória/arquivo para desenvolvimento
- **Maven** — gerenciamento de dependências e build

## Funcionalidades

- CRUD completo de **clientes**
- CRUD completo de **produtos**
- CRUD completo de **pedidos**, relacionando clientes e produtos
- Respostas em JSON seguindo o padrão REST

## Como executar

Pré-requisitos: Java 17+ e Maven instalados.

```bash
# Clone o repositório
git clone https://github.com/brunodsilv/baozi-store-api.git

# Entre na pasta do projeto
cd baozi-store-api

# Execute a aplicação
./mvnw spring-boot:run
```

A API sobe por padrão em `http://localhost:8080`.

## O que aprendi com este projeto

- Estruturar uma API REST com Spring Boot seguindo arquitetura em camadas (controller, service e repository)
- Modelar entidades e relacionamentos com JPA
- Trabalhar com operações CRUD e respostas HTTP adequadas
- Organizar um projeto Java com Maven

## Autor

**Bruno Soares** — graduando em Análise e Desenvolvimento de Sistemas, em transição de carreira para a tecnologia.

- GitHub: [@brunodsilv](https://github.com/brunodsilv)
- LinkedIn: [linkedin.com/in/brunodsoares](https://www.linkedin.com/in/brunodsoares)
