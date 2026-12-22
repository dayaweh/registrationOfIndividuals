# registrationOfIndividuals

🌐 [English](README.md) | **Português**

Aplicação de cadastro de usuários construída com **Spring Boot**. Expõe uma API REST com CRUD completo de usuários e profissões, além de uma interface web renderizada no servidor (Thymeleaf) para listar usuários. A persistência é feita com Spring Data JPA sobre um banco H2, e a evolução do schema é gerenciada pelo Flyway.

## Visão geral

O projeto segue uma arquitetura em camadas, organizada por pacote de funcionalidade:

```
Controller  →  Service  →  Repository  →  Banco de dados (H2)
    ↑             ↑
   DTO ←── Mapper ──→ Entidade (Model)
```

| Camada | Responsabilidade |
|---|---|
| **Controller** | Mapeia as rotas HTTP e monta respostas `ResponseEntity` com os status codes corretos |
| **Service** | Regras de negócio; converte entre entidades e DTOs através do mapper |
| **Repository** | Acesso a dados via `JpaRepository` (sem SQL escrito à mão) |
| **Model (Entidade)** | Entidades JPA mapeadas para tabelas do banco |
| **DTO / Mapper** | Desacopla o contrato da API do modelo de persistência |

### Modelo de domínio

- **`UserModel`** → tabela `tb_user_registration`: `id`, `name`, `email` (único), `img_url`, `age`, `rank` e um relacionamento `@ManyToOne` com profissão (FK `profession_id`).
- **`ProfessionsModel`** → tabela `tb_professions`: `professionId`, `profession`, `professionStatus` e uma referência `@OneToMany` de volta para os usuários (ignorada no JSON com `@JsonIgnore` para evitar serialização circular).

## API REST

### Usuários — `/User`

| Método | Rota | Descrição | Sucesso | Erro |
|---|---|---|---|---|
| `GET` | `/User/welcome` | Mensagem de boas-vindas | 200 | — |
| `GET` | `/User/listar` | Lista todos os usuários | 200 | — |
| `GET` | `/User/listar/{id}` | Busca usuário por ID | 200 | 404 |
| `POST` | `/User/criar` | Cria um usuário (corpo JSON) | 201 | — |
| `PUT` | `/User/alterar/{id}` | Atualiza um usuário | 200 | 404 |
| `DELETE` | `/User/deletar/{id}` | Remove um usuário | 200 | 404 |

### Profissões — `/profissoes`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/profissoes/listar` | Lista todas as profissões |
| `GET` | `/profissoes/listar/{id}` | Busca profissão por ID |
| `POST` | `/profissoes/criar` | Cria uma profissão |
| `PUT` | `/profissoes/alterar` | Placeholder (ainda não implementado) |
| `DELETE` | `/profissoes/deletar/{id}` | Remove uma profissão |

Exemplo de payload para `POST /User/criar`:

```json
{
  "name": "Jane Doe",
  "email": "jane@example.com",
  "imgUrl": "https://example.com/jane.png",
  "age": 28,
  "rank": "Senior",
  "professions": { "professionId": 1 }
}
```

## Interface web (Thymeleaf)

O `UserControllerUi` serve páginas renderizadas no servidor sob `/User/ui`:

| Rota | Template | Situação |
|---|---|---|
| `GET /User/ui/listar` | `userlisted.html` | ✅ Roteada |
| — | `addusers.html` | 🚧 Template pronto, rota pendente |
| — | `detailsuser.html` | 🚧 Template pronto, rota pendente |

## Stack tecnológica

- **Java 17**
- **Spring Boot 4.2.0** — `spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-flyway`
- **Hibernate / JPA** — ORM e mapeamento de entidades
- **H2** — banco de dados, com console web habilitado
- **Flyway** — migrations versionadas em `src/main/resources/db/migrations`
- **Thymeleaf** — template engine server-side
- **Lombok** — `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@ToString`
- **Maven** (Maven Wrapper incluído)

## Conceitos e conhecimentos aplicados

- **Design de API REST** com semântica HTTP correta: `@RestController`, `@RequestMapping`, `@GetMapping/@PostMapping/@PutMapping/@DeleteMapping`, `@PathVariable`, `@RequestBody`.
- **`ResponseEntity`** para controlar status codes (`200 OK`, `201 Created`, `404 Not Found`) e corpos de resposta.
- **Serialização/desserialização JSON** com Jackson, incluindo `@JsonIgnore` para quebrar ciclos em relacionamentos bidirecionais.
- **Padrão DTO + Mapper** para manter as entidades fora do contrato da API.
- **Arquitetura em camadas** e separação de responsabilidades (Controller / Service / Repository).
- **Injeção de Dependência** via construtor (`@Service`, `@Component`, `@Autowired`).
- **JPA / Hibernate**: `@Entity`, `@Table`, `@Id`, `@GeneratedValue(IDENTITY)`, `@Column`, `@ManyToOne` / `@OneToMany`, `@JoinColumn` (chaves estrangeiras).
- **Spring Data JPA**: CRUD derivado através do `JpaRepository`.
- Tratamento de registros ausentes com **`Optional`**.
- **Streams API** para conversão entidade → DTO.
- **Migrations de banco** com Flyway (`V2__add_rank_tb_user_registration.sql`) e `baseline-on-migrate`.
- **MVC com Thymeleaf**: `@Controller` + `Model` para renderizar views no servidor.
- **Configuração externalizada** por variáveis de ambiente.
- **Fluxo Git**: feature branches, Conventional Commits, pull requests.

## Como executar

### Pré-requisitos

- JDK 17+
- Não é necessário ter o Maven instalado (o wrapper está incluído)

### Configuração

O datasource é lido de variáveis de ambiente (veja `application.properties`):

| Variável | Descrição | Exemplo |
|---|---|---|
| `DATABASE_URL` | URL JDBC | `jdbc:h2:mem:registration` |
| `DATABASE_USERNAME` | Usuário do banco | `sa` |
| `DATABASE_PASSWORD` | Senha do banco | *(vazia ou a sua escolha)* |

### Execução

```bash
# Linux / macOS / Git Bash
export DATABASE_URL=jdbc:h2:mem:registration
export DATABASE_USERNAME=sa
export DATABASE_PASSWORD=
./mvnw spring-boot:run
```

```powershell
# Windows PowerShell
$env:DATABASE_URL="jdbc:h2:mem:registration"
$env:DATABASE_USERNAME="sa"
$env:DATABASE_PASSWORD=""
.\mvnw.cmd spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. O console do H2 fica em `http://localhost:8080/h2-console`.

### Testes

```bash
./mvnw test
```

## Estrutura do projeto

```
src/main/java/dev/java/registrationOfIndividuals/
├── RegistrationOfIndividualsApplication.java
├── Users/
│   ├── UserController.java      # Endpoints REST
│   ├── UserControllerUi.java    # Views Thymeleaf
│   ├── UserService.java
│   ├── UserRepository.java
│   ├── UserModel.java           # Entidade JPA
│   ├── UserDTO.java
│   └── UserMapper.java
└── Professions/
    ├── ProfessionsController.java
    ├── ProfessionsService.java
    ├── ProfessionsRepository.java
    └── ProfessionsModel.java
src/main/resources/
├── application.properties
├── db/migrations/               # Scripts Flyway
└── templates/                   # Templates Thymeleaf
```

## Próximos passos

- Rotas e métodos de controller para `addusers.html` e `detailsuser.html`
- Implementar `PUT /profissoes/alterar`
- Bean Validation nos DTOs e tratamento global de exceções
- Testes automatizados para services e controllers
