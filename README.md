# API Serratec Music

**Autor:** Enzo Marco Silveira Conversoa

## 1. Descrição do Projeto

API RESTful para a plataforma "Serratec Music", desenvolvida como trabalho prático. A API gerencia usuários, perfis, artistas, músicas e playlists, implementando todos os relacionamentos e endpoints CRUD necessários.

## 2. Tecnologias Utilizadas

* Java 17+
* Spring Boot (Web, Data JPA, Validation)
* JPA (Hibernate)
* PostgreSQL
* Maven
* Springdoc OpenAPI (Swagger)

## 3. Modelagem e Relacionamentos

* `Usuario` (1) <-> (1) `Perfil` (OneToOne)
* `Usuario` (1) <-> (N) `Playlist` (OneToMany)
* `Musica` (N) <-> (N) `Artista` (ManyToMany)
* `Playlist` (N) <-> (N) `Musica` (ManyToMany)

## 4. Documentação da API (Swagger)

Após iniciar a aplicação, a documentação interativa pode ser acessada em:

* **Swagger UI:** http://localhost:8080/swagger-ui/index.html
* **API Docs (JSON):** http://localhost:8080/v3/api-docs

## 5. Instruções de Execução

### Pré-requisitos

* JDK 17+
* PostgreSQL

### Configuração

1.  **Clone o repositório:**

2.  **Crie o Banco de Dados:**
    Crie um banco de dados no PostgreSQL chamado `serratec_music`

3.  **Configure as credenciais:**
    Edite o arquivo `src/main/resources/application.properties` e atualize seu `username` e `password` do PostgreSQL:
    spring.datasource.username=seu-usuario-postgres
    spring.datasource.password=sua-senha-postgres

