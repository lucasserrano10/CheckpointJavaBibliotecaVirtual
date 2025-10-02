Biblioteca Comunitária – Projeto Spring Boot
Descrição

Este projeto é uma aplicação web simples para gerenciar livros e empréstimos de uma biblioteca comunitária, desenvolvida com Spring Boot, MVC, JPA, Thymeleaf e H2 Database.
O sistema permite o cadastro de livros e usuários, registro de empréstimos e devoluções, e listagem de informações relevantes.

Funcionalidades
1. Cadastro de Livros

Cada livro possui: título, autor, ano de publicação e status (disponível ou emprestado).

Funcionalidades: inserir, editar e excluir livros.

Ao cadastrar, o livro começa com status disponível.

2. Cadastro de Usuários

Cada usuário possui: nome e e-mail.

Funcionalidades: inserir e listar usuários.

3. Registro de Empréstimos

Um empréstimo é vinculado a um livro e um usuário.

Inclui data de retirada e data prevista para devolução.

Ao devolver o livro, o status retorna para disponível.

4. Listagens

Listar todos os livros cadastrados.

Listar apenas livros disponíveis.

Listar os empréstimos ativos (quem pegou, qual livro e até quando).

Tecnologias Utilizadas

Java 17+

Spring Boot (Web, JPA, Thymeleaf)

H2 Database (banco de dados em memória)

Maven (gerenciamento de dependências)
