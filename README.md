# Medfutura Pessoas API

API REST simples para CRUD de pessoas, desenvolvida para o desafio técnico do processo
seletivo backend Medfutura. Implementada em **Java 21 + Quarkus 3.15.1**, seguindo
arquitetura hexagonal (ports & adapters), com persistência em **PostgreSQL** via
Panache/Hibernate ORM e migrações de banco gerenciadas pelo **Flyway**.

## Estrutura do projeto

```
src/main/java/br/com/medfutura
├── domain/entity              -> entidade de domínio (Pessoa)
├── application
│   ├── dto                    -> PessoaRequest / PessoaResponse
│   ├── exceptions             -> exceções de negócio
│   ├── port/in         -> use cases (interfaces de entrada)
│   ├── port/out        -> output ports (interfaces de saída)
│   ├── usecase         -> implementação dos use cases
│   └── validations            -> regras de validação do payload
└── infrastructure
    ├── database        -> entidade JPA, repositório Panache, mapper e adapter Postgres
    ├── exceptions             -> ExceptionMapper único, centralizando o tratamento de erros HTTP
    └── rest            -> recurso REST (endpoints)
```

## Tecnologias e bibliotecas

Todas as dependências e suas versões estão declaradas no `build.gradle` (equivalente ao
`requirements.txt`/`package.json` para o ecossistema Java):

- Java 21
- Quarkus 3.15.1 (`quarkus-resteasy-reactive-jackson`, `quarkus-hibernate-orm-panache`,
  `quarkus-jdbc-postgresql`, `quarkus-flyway`)
- PostgreSQL 15
- Lombok
- Gradle

## Como rodar

### Opção 1 — Docker (recomendado)

Requer apenas Docker e Docker Compose instalados. Sobe o banco de dados **e** a API:

```bash
docker compose up --build
```

A API ficará disponível em `http://localhost:8080`.

### Opção 2 — Local (Gradle + banco via Docker)

1. Suba apenas o banco de dados:
   ```bash
   docker compose up postgres
   ```
2. Rode a aplicação:
   ```bash
   ./gradlew quarkusDev
   ```

A aplicação usa o arquivo `.env` como referência para as variáveis de ambiente
(usuário, senha, porta e URL JDBC do banco). As migrações do Flyway (localizadas em
`src/main/resources/db/migration`) são executadas automaticamente na inicialização,
criando as tabelas `pessoas` e `pessoa_stack`. O arquivo `database.sql`, na raiz do
projeto, contém o mesmo script para criação manual do banco e das tabelas, caso
necessário.

## Endpoints

Base URL local: `http://localhost:8080`

### `POST /pessoas` — cria uma pessoa

Corpo esperado:

```json
{
  "apelido": "jose",
  "nome": "José Roberto",
  "nascimento": "2000-10-01",
  "stack": ["C#", "Node", "Oracle"]
}
```

- `apelido`: obrigatório, único (case-insensitive), até 32 caracteres
- `nome`: obrigatório, até 100 caracteres
- `nascimento`: obrigatório, formato `AAAA-MM-DD`
- `stack`: opcional, lista de strings, cada elemento obrigatório e com até 32 caracteres

### `GET /pessoas/{id}` — consulta uma pessoa

### `GET /pessoas?t={termo}` — busca por termo

### `PUT /pessoas/{id}` — atualiza uma pessoa

Aceita o mesmo corpo do `POST`.

### `DELETE /pessoas/{id}` — remove uma pessoa

## Funcionalidades não incluídas

- Testes automatizados não foram incluídos, mas a estrutura em
  camadas foi pensada para facilitar a adição
  de testes unitários e de integração posteriormente.
