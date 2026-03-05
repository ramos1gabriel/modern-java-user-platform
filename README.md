# 🚀 Modern Java User Platform

Projeto criado para estudar e aplicar **arquitetura moderna em
aplicações Java**, utilizando tecnologias atuais do ecossistema backend
e práticas de engenharia de software usadas em ambientes corporativos.

O objetivo é construir uma API **cloud-ready**, seguindo princípios de
**Clean Architecture**, com containerização, integração contínua e boas
práticas de desenvolvimento.

------------------------------------------------------------------------

## 🧠 Objetivo do Projeto

Treinar e consolidar conhecimentos em:

-   Arquitetura moderna para aplicações Java
-   Boas práticas de separação de camadas
-   Desenvolvimento de APIs escaláveis
-   Deploy em ambientes cloud
-   Automação de build e integração contínua

O projeto também utiliza ferramentas modernas de desenvolvimento como o
**IntelliJ IDEA Ultimate** e o **GitHub Copilot** para auxiliar no
desenvolvimento e code review.

------------------------------------------------------------------------

## 🧰 Stack Tecnológica

-   Java 21
-   Spring Boot
-   MongoDB
-   Docker
-   GitHub Actions
-   Clean Architecture
-   REST APIs

------------------------------------------------------------------------

## 🏗️ Arquitetura

O projeto segue o padrão **Clean Architecture**, separando
responsabilidades em diferentes camadas:

    application
     ├── controller
     ├── dto
     ├── mapper
     └── usecase

    domain
     ├── model
     └── repository

    infrastructure
     ├── config
     ├── repository
     └── security

Fluxo da aplicação:

    Client
     ↓
    Controller
     ↓
    UseCase
     ↓
    Domain
     ↓
    Repository
     ↓
    Database (MongoDB)

Essa abordagem garante:

-   baixo acoplamento
-   alta testabilidade
-   facilidade de evolução da arquitetura

------------------------------------------------------------------------

## 🐳 Executando o Projeto

### 1️⃣ Subir o MongoDB com Docker

``` bash
docker run -d -p 27017:27017 --name mongo mongo
```

### 2️⃣ Rodar a aplicação

``` bash
./mvnw spring-boot:run
```

A API estará disponível em:

    http://localhost:8080

------------------------------------------------------------------------

## 🔁 CI/CD

O projeto utiliza **GitHub Actions** para automação de build e validação
da aplicação.

Pipeline inclui:

-   build do projeto
-   execução de testes
-   preparação para containerização

------------------------------------------------------------------------

## ☁️ Deploy

A aplicação foi projetada para ser facilmente implantada em ambientes
cloud como:

-   Microsoft Azure
-   DigitalOcean

Utilizando containers Docker para facilitar a portabilidade.

------------------------------------------------------------------------

## 📚 Propósito Educacional

Este projeto foi criado como laboratório de aprendizado para explorar:

-   novas funcionalidades do Java moderno
-   arquitetura de software
-   integração com cloud
-   automação de pipelines de desenvolvimento

------------------------------------------------------------------------

## 👨‍💻 Autor

Gabriel Sousa\
Senior Java Software Developer
