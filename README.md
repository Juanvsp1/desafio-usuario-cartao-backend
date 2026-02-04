# 📦 Projeto Usuário & Cartão

API REST desenvolvida em **Spring Boot** para gerenciamento de **Usuários** e **Cartões**, permitindo criação, listagem, ativação/inativação e exclusão de cartões vinculados a usuários.

Projeto desenvolvido como **desafio técnico**, seguindo boas práticas de arquitetura, documentação e versionamento de banco de dados.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Data JPA**
- **H2 Database (em memória)**
- **Flyway** (migração de banco de dados)
- **Swagger / OpenAPI (springdoc)**
- **Maven**
- **Angular** (frontend separado)

---

## 📂 Estrutura do Projeto

src/main/java
├── config → Configurações globais (CORS)
├── controller → Controllers REST
├── dto → Objetos de transferência de dados (DTO)
├── entity → Entidades JPA
├── repository → Repositórios JPA
├── service → Regras de negócio
└── UsuarioCartaoApplication.java

---

## 🧠 Funcionalidades

### 👤 Usuários
- Criar usuário
- Listar usuários
- Buscar usuário por ID
- Atualizar usuário
- Remover usuário

### 💳 Cartões
- Criar cartão vinculado a um usuário
- Listar cartões por usuário
- Ativar / Inativar cartão
- Excluir cartão

---

## 🗄️ Banco de Dados

- Banco **H2 em memória**
- Console disponível em:

http://localhost:8080/h2-console

**Configurações padrão:**
- JDBC URL: `jdbc:h2:mem:usuariodb`
- Usuário: `sa`
- Senha: *(em branco)*

---

## 🔁 Flyway (Migração)

O projeto utiliza **Flyway** para controle de versão do banco de dados.

- Scripts localizados em:
src/main/resources/db/migration

- Exemplo:
V1__create_usuario_e_cartao.sql


O Flyway executa automaticamente as migrations ao subir a aplicação.

---

## 📑 Documentação da API (Swagger)

A documentação interativa da API está disponível em:

http://localhost:8080/swagger-ui.html

Permite:
- Testar endpoints
- Visualizar contratos de request/response
- Facilitar integração com frontend

---

## ▶️ Como Executar o Projeto

### Backend (Spring Boot)

```
mvn clean install
mvn spring-boot:run
```

Aplicação disponível em:
http://localhost:8080

---

## 🔗 Frontend (Angular)

O frontend é executado separadamente e consome esta API.
```
npm install
ng serve
```
Frontend disponível em:
http://localhost:4200

## 🧪 Testes

Testes básicos configurados com Spring Boot Test

Estrutura pronta para expansão

## 📌 Observações Finais

Projeto estruturado seguindo boas práticas REST

Código comentado e organizado para facilitar manutenção

Swagger e Flyway implementados como requisitos diferenciais

## 👨‍💻 Autor

Juan Vinícius da Silva Passos
