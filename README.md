# Tokio Marine — API de Agendamento de Transferências

API REST para agendamento e consulta de transferências bancárias, com cálculo de taxa
por faixa de antecedência (dias entre a data de agendamento e a data da transferência).

## Stack e versões

| Ferramenta | Versão | Uso |
|------------|--------|-----|
| Java | 11 | Linguagem (`java.version` no `pom.xml`) |
| Spring Boot | 2.7.18 | Web (REST), Data JPA, Bean Validation |
| Maven | Wrapper (`mvnw` / `mvnw.cmd`) | Build; dispensa instalação local do Maven |
| H2 Database | Gerenciada pelo BOM | Banco em memória para persistência |
| Flyway | Gerenciada pelo BOM | Versionamento do schema (`src/main/resources/db/migration`) |
| Lombok | Gerenciada pelo BOM | Redução de boilerplate (builders, construtores, getters) |
| MapStruct | 1.6.3 | Mapeamento entre camadas (entidade JPA ↔ domínio) |

## Decisões arquiteturais

O projeto segue **Arquitetura Hexagonal (Ports & Adapters)**, organizada em três módulos
por pacote, com a dependência apontando sempre para dentro (core):

- **`core`** — regras de negócio, sem dependência de Spring Web/Data na essência:
  - `domain/model`, `domain/valueobject` (`Money`, `AccountNumber`) e `domain/service`
    (`TransferFeeCalculator`): o cálculo de taxa vive no domínio, puro e testável.
  - `application/usecase`: casos de uso (`ScheduleTransferUseCase`, `GetTransferUseCase`,
    `ListTransfersUseCase`, `DeleteTransferUseCase`) orquestram o fluxo.
  - `application/port/outbound`: interfaces de persistência (`TransferRepository`,
    `TransferFeeRangeRepository`) definidas pelo core e implementadas pelo outbound.
- **`inbound/rest`** — adaptador de entrada: controllers, DTOs de request/response,
  CORS e tratamento global de exceções. Não contém regra de negócio.
- **`outbound/persistence`** — adaptador de saída: entidades JPA, repositórios Spring
  Data, adaptadores que implementam as portas e mapeadores MapStruct.

Outras decisões:

- **Exceção de domínio única** (`DomainException`) carregando código de erro e status
  HTTP (400/404/422); o `GlobalExceptionHandler` converte para `ErrorResponse`, evitando
  hierarquias de exceção espalhadas pela aplicação.
- **Flyway com `ddl-auto: validate`**: o schema nasce das migrations versionadas
  (`V1__create_transfer_fee_ranges.sql` a `V3__insert_initial_transfer_fee_ranges.sql`),
  que também semeiam as faixas de taxa; o Hibernate apenas valida.
- **Banco H2 em memória**: sobe e derruba junto com a aplicação, ideal para ambiente de
  demonstração; trocar por outro banco exige apenas ajustar `spring.datasource` no
  `application.yml`.
- **IDs como `UUID` no domínio**, persistidos como string no H2 por simplicidade.

## Endpoints

Base path: `/api/transfers`

| Método | Rota | Descrição | Sucesso |
|--------|------|-----------|---------|
| POST | `/api/transfers` | Agenda uma transferência | 201 |
| GET | `/api/transfers?page&size` | Extrato paginado (size 1–100) | 200 |
| GET | `/api/transfers/{id}` | Consulta por identificador | 200 / 404 |
| DELETE | `/api/transfers/{id}` | Exclui um agendamento | 204 / 404 |

Erros de validação retornam HTTP 400; antecedência acima de 50 dias sem faixa aplicável
retorna HTTP 422 (`TAXA_NAO_APLICAVEL`). A coleção completa de requisições, incluindo
cenários de erro, está em `postman/tokiomarine-transfers.postman_collection.json`.

### Regras de taxa

`taxa = taxaFixa + (valor × percentual)`, conforme a antecedência em dias:

| Dias | Taxa fixa | Percentual |
|------|-----------|------------|
| 0 | 3,00 | 2,5% |
| 1–10 | 12,00 | 0% |
| 11–20 | 0,00 | 8,2% |
| 21–30 | 0,00 | 6,9% |
| 31–40 | 0,00 | 4,7% |
| 41–50 | 0,00 | 1,7% |

## Como executar

Pré-requisito: **JDK 11** instalado (o Maven Wrapper cuida do próprio Maven).

### Via Maven Wrapper

```bash
# Linux/macOS
./mvnw spring-boot:run

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. As migrations Flyway são aplicadas na
inicialização e o console do H2 fica disponível em
`http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:tokiomarine`, usuário `sa`,
senha vazia).

### Via JAR empacotado

```bash
./mvnw clean package
java -jar target/tokiomarine-1.0.0.jar
```

### Testando com Postman

Importe `postman/tokiomarine-transfers.postman_collection.json` no Postman e execute a
coleção: os testes embutidos validam status HTTP, campos da resposta e capturam o
`transferId` para reutilização nas consultas e exclusões.
