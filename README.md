# Estoque API

> **Status:** Em desenvolvimento

API REST para controle e gerenciamento de estoque desenvolvida em **Java** com **Spring Boot** e **MySQL**. O projeto faz parte dos meus estudos práticos de desenvolvimento backend e arquitetura de APIs durante a graduação em Ciência da Computação.

## Tecnologias utilizadas
- **Java 25**
- **Spring Boot**
- **Spring Data JPA** (Hibernate)
- **Jakarta Validation**
- **MySQL 8.0**
- **Maven**

## O que já foi implementado
- Estrutura base do projeto Spring Boot configurada com Maven e MySQL
- Entidade `Categoria` com validações via Jakarta Validation
- Camada de persistência com `CategoriaRepository` (Spring Data JPA)
- Camada de regra de negócio iniciada (`CategoriaService`)
- Proteção de credenciais locais com `.gitignore` e modelo `application-example.properties`

## Próximos passos
- [ ] Implementar os endpoints REST (`CategoriaController`)
- [ ] Adicionar entidade e CRUD completo de `Produto`
- [ ] Implementar registro de movimentações de estoque (entradas e saídas)
- [ ] Documentar os endpoints para testes

## Como executar localmente
1. Clone este repositório:
   ```bash
   git clone [https://github.com/pedroassouza/estoque-api.git](https://github.com/pedroassouza/estoque-api.git)
   ```
2. Acesse a pasta do projeto:
   ```bash
   cd estoque-api
   ```
3. Crie um banco de dados no MySQL com o nome `controle_estoque`.
4. Na pasta `src/main/resources/`, duplique o arquivo `application-example.properties` e renomeie a cópia para `application.properties`.
5. No arquivo `application.properties`, preencha com o seu usuário e senha locais do MySQL:
   ```properties
   spring.datasource.username=SEU_USUARIO
   spring.datasource.password=SUA_SENHA
   ```
6. Execute a classe `EstoqueApiApplication.java` pela sua IDE (VS Code / IntelliJ) ou rode pelo terminal:
   ```bash
   ./mvnw spring-boot:run
   ```

## Autor
Desenvolvido por **Pedro** — [GitHub](https://github.com/pedroassouza)
