# 📚 Challenge - LiterAlura | Programa ONE - Oracle Next Education

Este projeto é um **catálogo de livros em Java**, desenvolvido como parte do desafio do **Programa ONE – Oracle Next Education (Grupo 8)**.

A aplicação consome a **API Gutendex** para buscar informações de livros, permitindo que o usuário interaja com um menu no terminal para consultar e armazenar dados em um banco local.

---

## ⚙️ Funcionalidades

O programa oferece um menu interativo com as seguintes opções:

1. Buscar livro pelo título
2. Listar livros registrados
3. Listar autores registrados
4. Listar autores vivos em determinado ano
5. Listar livros em um determinado idioma
6. Sair

---

## 🔑 Configuração

Antes de executar a aplicação, verifique se o arquivo `application.properties` contém as configurações corretas do banco de dados.

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/liter_db
spring.datasource.username=postgres
spring.datasource.password=admin
spring.jpa.hibernate.ddl-auto=update
```

## 📦 Tecnologias Utilizadas

* Java 21
* Spring Boot
* PostgreSQL
* API: Gutendex
* Gradle

## 👤 Autor

<p align="center">
  <img src="https://avatars.githubusercontent.com/u/89622689?v=4" width="200px"><br>
  <strong>Davi Alves da Costa</strong><br>
  <a href="https://github.com/Davi-AlvesC">@Davi-AlvesC</a>
</p>
