# 🚗 Sistema de Estacionamento — Spring Boot + PostgreSQL

Este projeto é um **sistema de gerenciamento de estacionamento**, desenvolvido em **Java com Spring Boot**, utilizando **JPA/Hibernate** e **PostgreSQL** como banco de dados.  
Ele permite **registrar clientes, veículos e estadias**, relacionando tudo de forma estruturada — como seria em um sistema real de controle de pátio de estacionamento.

---

## 🧩 Funcionalidades

- ✅ Cadastro, listagem, atualização e exclusão de **Clientes**
- ✅ Cadastro, listagem e exclusão de **Veículos** associados a clientes
- ✅ Cadastro, listagem e exclusão de **Estadias** (entrada/saída e valor total)
- ✅ Relacionamentos com **JPA**:
  - Cliente → Veículo (**1:N**)
  - Veículo → Estadia (**1:N**)
  - Estadia → Cliente / Veículo (**N:1**)
- ✅ API REST totalmente funcional para integração com frontend ou mobile
- ✅ Tratamento de loops JSON com `@JsonManagedReference` e `@JsonBackReference`

---

## ⚙️ Tecnologias Utilizadas

| Categoria | Tecnologias |
|------------|--------------|
| Linguagem | Java 17 |
| Framework | Spring Boot 3 (Web, JPA, DevTools) |
| Banco de Dados | PostgreSQL |
| ORM | Hibernate (via Spring Data JPA) |
| Build Tool | Maven |
| Teste da API | Postman / Insomnia |

---

## 🏗️ Estrutura do Projeto

src/
├─ main/java/com/estacionamento/estacionamento/
│ ├─ Controller/ → Camada de controle (endpoints REST)
│ ├─ Entity/ → Entidades JPA (Cliente, Veiculo, Estadia)
│ ├─ Repository/ → Interfaces JpaRepository
│ └─ Service/ → Regras de negócio e operações CRUD
│
└─ resources/
├─ application.properties → Configurações do banco de dados
└─ static / templates → (caso adicione frontend futuramente)



---

## 💾 Configuração do Banco de Dados

No arquivo `application.properties`, ajuste suas credenciais:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/estacionamento
spring.datasource.username=postgres
spring.datasource.password=123456
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
🚀 Como Executar o Projeto
1️⃣ Clone o repositório


git clone https://github.com/seuusuario/estacionamento-spring.git
2️⃣ Acesse o diretório


cd estacionamento-spring
3️⃣ Configure o banco PostgreSQL

Crie um banco chamado estacionamento

Ajuste as credenciais no application.properties

4️⃣ Execute a aplicação


mvn spring-boot:run
A API ficará disponível em:


http://localhost:8080
📮 Testando no Postman
🔹 Criar Cliente
POST /clientes


{
  "nome": "João Silva",
  "telefone": "11999999999",
  "email": "joao@gmail.com"
}
🔹 Criar Veículo
POST /veiculos


{
  "placa": "ABC1234",
  "modelo": "Fiat Uno",
  "cor": "Branco",
  "cliente": { "id": 1 }
}
🔹 Criar Estadia
POST /estadias


{
  "dataEntrada": "2025-11-13",
  "dataSaida": "2025-11-14",
  "valorPagar": 50.0,
  "cliente": { "id": 1 },
  "veiculo": { "id": 1 }
}