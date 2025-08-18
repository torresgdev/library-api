# API de Gerenciamento de Livros

Uma API RESTful completa para gerenciar uma biblioteca de livros, construída com Java e o framework Spring Boot.

## 📚 Visão Geral do Projeto

Este projeto é uma API de gerenciamento de livros (CRUD: Create, Read, Update, Delete) que permite registrar, listar, buscar, atualizar e excluir livros. A API foi desenvolvida seguindo os princípios de uma arquitetura limpa e com as melhores práticas de segurança e design de APIs.

---

## 🛠️ Tecnologias Utilizadas

O projeto foi construído com um conjunto de ferramentas robustas e modernas:

-   **Java 17+**: Linguagem de programação.
-   **Spring Boot 3.2.x**: Framework para construção de APIs e microserviços.
-   **Spring Data JPA**: Para abstração e persistência de dados.
-   **MySQL**: Banco de dados relacional.
-   **Lombok**: Para reduzir o boilerplate de código.
-   **OpenAPI (Swagger UI)**: Para documentação e testes interativos da API.
-   **Spring Security**: Para controle de acesso e segurança (configurado para permitir todas as rotas em desenvolvimento).
-   **Jakarta Validation**: Para validação de dados de entrada.

---

## 🚀 Configuração e Execução

Para rodar a aplicação localmente, siga os passos abaixo:

### Pré-requisitos

-   JDK 17 ou superior.
-   MySQL instalado e rodando.
-   Maven instalado.

### 1. Clonar o Repositório

```bash
git clone 
cd bookshop
```

### 2. Configurar o Banco de Dados
   Crie um banco de dados MySQL com o nome bookshop_db (ou o nome que você preferir).

Altere o arquivo src/main/resources/application.properties com as credenciais do seu banco de dados:

```bash
spring.datasource.url=jdbc:mysql://localhost:3306/bookshop_db?useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=sua_senha_aqui
```

### 3. Rodar a Aplicação
Você pode rodar a aplicação usando o Maven:

```bash
./mvnw spring-boot:run
```
A aplicação estará disponível em http://localhost:8080.

---
## 🗺️ Endpoints da API
A documentação completa dos endpoints e um cliente de teste interativo estão disponíveis no Swagger UI.

Documentação Interativa (Swagger UI)
Acesse a URL para visualizar e testar todos os endpoints:

http://localhost:8080/swagger-ui.html


                        ![img.png](img.png)

---
## 🏗️ Arquitetura do Projeto
O projeto segue a arquitetura em camadas (domain, application, infrastructure), que visa manter o código organizado, testável e desacoplado.

domain: Contém o modelo de domínio (Book) e as exceções de negócio.

application: Gerencia a lógica da aplicação, com serviços (BookService) e objetos de transferência de dados (DTOs).

infrastructure: Lida com a persistência de dados (BookRepository), controladores (BookController) e outras configurações externas.

---
## 💡 Próximos Passos (Roadmap)
Futuramente, a API pode ser expandida com as seguintes funcionalidades:

Autenticação e Autorização: Implementar a lógica de autenticação com JWT e autorização de rotas com Spring Security.

Categorias: Adicionar uma entidade Category e relacioná-la com Book.

Usuários: Adicionar a entidade User e associar livros a usuários (leitores/autores).

Testes: Adicionar testes unitários e de integração para garantir a estabilidade.
---
Desenvolvido por Gabriel Torres