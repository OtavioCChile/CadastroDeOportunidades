# Sistema de Gerenciamento de Oportunidades

Um projeto de aplicação web simples desenvolvido em **Spring Boot** para realizar as operações de **CRUD** (Criar, Ler, Atualizar e Excluir) de "Oportunidades". A aplicação permite cadastrar oportunidades, atribuí-las a um responsável e gerenciar seus dados em uma interface web.

## 🚀 Tecnologias Utilizadas

Este projeto foi construído utilizando as seguintes tecnologias:

* **Java 17+**
* **Spring Boot:** Framework principal para o backend.
* **Spring MVC:** Para a construção dos controllers e endpoints RESTful.
* **Spring Data JPA:** Para a persistência de dados e comunicação com o banco.
* **Thymeleaf:** Motor de templates para renderizar as páginas HTML no lado do servidor.
* **H2 Database:** Banco de dados em memória para desenvolvimento e testes.
* **Bootstrap 5:** Framework CSS para a estilização das páginas web.
* **Maven**: Gerenciador de dependências e build.

## ✨ Funcionalidades

* **Listar Oportunidades:** Visualização de todas as oportunidades cadastradas em uma tabela.
* **Adicionar Oportunidade:** Formulário para criar uma nova oportunidade, associando-a a um responsável.
* **Editar Oportunidade:** Formulário para atualizar os dados de uma oportunidade existente.
* **Excluir Oportunidade:** Remoção de uma oportunidade do banco de dados (com diálogo de confirmação).

## 🗂️ Estrutura do Projeto

O projeto segue a arquitetura padrão de aplicações Spring Boot, dividida nas seguintes camadas:

* `model`: Contém as entidades JPA (`Oportunidade.java` e `Responsavel.java`) que mapeiam as tabelas do banco de dados.
* `repository`: Contém as interfaces do Spring Data JPA (`OportunidadeRepository.java` e `ResponsavelRepository.java`) para acesso aos dados.
* `service`: Contém a lógica de negócio (`OportunidadeService.java` e `ResponsavelService.java`), servindo como intermediário entre o controller e o repositório.
* `controller`: Contém o `OportunidadeController.java`, responsável por mapear as requisições HTTP e retornar as views (páginas Thymeleaf).
* `resources/templates`: Contém os arquivos HTML do Thymeleaf (`oportunidade.html` e `oportunidadeAdd.html`).
* `resources/application.properties`: Arquivo de configuração da aplicação.

## 🗃️ Database (Entidades)

### `Responsavel`

| Campo | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | `int` | Chave primária |
| `nome` | `String` | Nome do responsável |

### `Oportunidade`

| Campo | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | `long` | Chave primária |
| `descricao` | `String` | Descrição da oportunidade |
| `responsavel`| `Responsavel`| Chave estrangeira (ManyToOne) |
| `dataCadastro` | `Date` | Data de cadastro |
| `dataExecucao`| `Date` | Data de execução/finalização |

---

## 🗺️ Endpoints (Páginas)

A aplicação define os seguintes endpoints para navegação:

* **`GET /`**
    * **Descrição:** Exibe a página principal com a lista de todas as oportunidades cadastradas.
    * **View:** `oportunidade.html`

* **`GET /add`**
    * **Descrição:** Exibe o formulário para a criação de uma nova oportunidade. Carrega a lista de responsáveis para o dropdown.
    * **View:** `oportunidadeAdd.html`

* **`GET /edit/{id}`**
    * **Descrição:** Exibe o mesmo formulário de adição, mas preenchido com os dados da oportunidade correspondente ao `{id}` para edição.
    * **View:** `oportunidadeAdd.html`

* **`POST /save`**
    * **Descrição:** Processa o envio do formulário (tanto de adição quanto de edição). Salva ou atualiza a oportunidade no banco de dados e redireciona para a lista principal (`/`).
    * **View:** Redireciona para `/`

* **`GET /delete/{id}`**
    * **Descrição:** Exclui a oportunidade correspondente ao `{id}` e redireciona para a lista principal.
    * **View:** Redireciona para `/`

---

## ▶️ Como Executar

1.  **Clone o repositório**

2.  **Construa o projeto (usando Maven):**
    ```bash
    mvn clean install
    ```

3.  **Execute a aplicação:**
    ```bash
    java -jar target/oportunidade-0.0.1-SNAPSHOT.jar
    ```
    *(O nome do `.jar` pode variar).*

4.  **Acesse a aplicação:**
    Abra seu navegador e acesse:
    **`http://localhost:8081`**

5.  **Acesse o Console H2 (Opcional):**
    Para visualizar o banco de dados em memória, acesse:
    **`http://localhost:8081/h2-console`**

    Use as seguintes configurações (definidas em `application.properties`):
    * **Driver Class:** `org.h2.Driver`
    * **JDBC URL:** `jdbc:h2:mem:bancodb`
    * **User Name:** (O que estiver em `spring.datasource.username`)
    * **Password:** (O que estiver em `spring.datasource.password`)