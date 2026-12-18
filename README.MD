# Sistema de Estacionamento — Spring Boot + PostgreSQL

Sistema de gerenciamento de estacionamento desenvolvido em Java com Spring Boot, utilizando JPA/Hibernate e PostgreSQL como banco de dados. Permite registrar clientes, veículos e estadias, relacionando tudo de forma estruturada, como em um sistema real de controle de pátio de estacionamento.

## Tecnologias

- Java 21
- Spring Boot 3.5.7 (Spring Web, Spring Data JPA, Spring Boot DevTools)
- Bean Validation
- PostgreSQL
- Hibernate (via Spring Data JPA)
- Lombok
- Maven (com Maven Wrapper)

## Funcionalidades

- Cadastro, listagem, busca por ID e exclusão de **clientes**
- Cadastro, listagem, busca por ID e exclusão de **veículos** associados a clientes
- Cadastro, listagem, busca por ID, atualização e exclusão de **estadias** (entrada/saída e valor total)
- Relacionamentos com JPA:
  - Cliente → Veículo (**1:N**)
  - Veículo → Estadia (**1:N**)
  - Estadia → Cliente / Veículo (**N:1**)
- Tratamento de loops de serialização JSON com `@JsonManagedReference` e `@JsonBackReference`

## Estrutura do projeto

```text
src/main/java/com/estacionamento/estacionamento/
├── Controller/   → camada de controle (endpoints REST)
├── Entity/       → entidades JPA (Cliente, Veiculo, Estadia)
├── Repository/   → interfaces JpaRepository
└── Service/      → regras de negócio (estadias)
src/main/resources/
└── application.properties → configurações do banco de dados
```

## Pré-requisitos

- JDK 21
- PostgreSQL em execução localmente

## Como rodar

1. Clone o repositório:

   ```bash
   git clone https://github.com/CezinhaDev/estacionamento-api-spring.git
   cd estacionamento-api-spring
   ```

2. Crie o banco de dados no PostgreSQL:

   ```sql
   CREATE DATABASE estacionamento;
   ```

3. Configure a conexão em `src/main/resources/application.properties`, usando as suas credenciais locais (não versione senhas reais):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/estacionamento
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

4. Execute a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

A API ficará disponível em `http://localhost:8080`.

## Endpoints

### Clientes

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/clientes` | Criar cliente |
| `GET` | `/clientes` | Listar clientes |
| `GET` | `/clientes/{id}` | Buscar cliente por ID |
| `DELETE` | `/clientes/{id}` | Deletar cliente |

```json
{
  "nome": "João Silva",
  "telefone": "11999999999",
  "email": "joao@gmail.com"
}
```

### Veículos

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/veiculos` | Criar veículo (o cliente informado precisa existir) |
| `GET` | `/veiculos` | Listar veículos |
| `GET` | `/veiculos/{id}` | Buscar veículo por ID |
| `DELETE` | `/veiculos/{id}` | Deletar veículo |

```json
{
  "placa": "ABC1234",
  "modelo": "Fiat Uno",
  "cor": "Branco",
  "cliente": { "id": 1 }
}
```

### Estadias

| Método | Rota | Descrição |
| --- | --- | --- |
| `POST` | `/estadias` | Criar estadia |
| `GET` | `/estadias` | Listar estadias |
| `GET` | `/estadias/{id}` | Buscar estadia por ID |
| `PUT` | `/estadias/{id}` | Atualizar estadia |
| `DELETE` | `/estadias/{id}` | Deletar estadia |
| `GET` | `/estadias/teste` | Verificação: retorna `API funcionando!` |

```json
{
  "dataEntrada": "2025-11-13",
  "dataSaida": "2025-11-14",
  "valorPagar": 50.0,
  "cliente": { "id": 1 },
  "veiculo": { "id": 1 }
}
```

Os endpoints podem ser testados com Postman ou Insomnia.
