# Loja Baozi API

API REST desenvolvida para a disciplina de Desenvolvimento Web Back-End do Centro Universitário UNINTER.

## Sobre o projeto

O projeto tem como objetivo informatizar o controle de clientes, produtos e pedidos de uma pequena loja especializada na venda de pão chinês.

A aplicação permite cadastrar, listar, consultar e excluir registros, utilizando uma API REST desenvolvida com Java e Spring Boot.

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman

## Funcionalidades

### Clientes

- Cadastrar cliente
- Listar clientes
- Consultar cliente por ID
- Excluir cliente

### Produtos

- Cadastrar produto
- Listar produtos
- Consultar produto por ID
- Excluir produto

### Pedidos

- Cadastrar pedido
- Listar pedidos
- Consultar pedido por ID
- Excluir pedido

## Estrutura do projeto

```text
src/main/java/br/com/lojabaozi/api/
├── controller/
│   ├── ClienteControlador.java
│   ├── ProdutoControlador.java
│   └── PedidoControlador.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepositorio.java
│   ├── ProdutoRepositorio.java
│   └── PedidoRepositorio.java
└── LojaBaoziAplicacao.java
```

## Endpoints da API

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| DELETE | /clientes/{id} | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| DELETE | /produtos/{id} | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| DELETE | /pedidos/{id} | Excluir pedido |

## Como executar

É necessário possuir o Java JDK 21 instalado.

Clone o repositório:

```bash
git clone https://github.com/Maey-dev/loja-baozi-api.git
cd loja-baozi-api
```

Execute a aplicação no Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível em:

http://localhost:8080

## Banco de dados

A aplicação utiliza o banco de dados relacional H2, com armazenamento persistente em arquivo local.

As tabelas são criadas automaticamente pelo Hibernate.

O console do banco pode ser acessado em:

http://localhost:8080/h2-console

| Configuração | Valor |
|---|---|
| Driver | org.h2.Driver |
| JDBC URL | jdbc:h2:file:./dados/loja-baozi;DB_CLOSE_ON_EXIT=FALSE |
| Usuário | sa |
| Senha | Vazia |

## Testes

Os endpoints foram testados manualmente utilizando o Postman, verificando as operações de cadastro, listagem, consulta por ID e exclusão das três entidades.

## Autora

Maeyve Dias Aguiar

Projeto acadêmico — Desenvolvimento Web Back-End, UNINTER, 2026.