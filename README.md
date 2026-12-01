# TaskManager API

API REST para gerenciamento de tarefas desenvolvida com Java 21 e Spring Boot, com autenticação JWT, controle de acesso por usuário, persistência de dados com PostgreSQL e containerização com Docker.

O projeto tem como objetivo aplicar conceitos e boas práticas de desenvolvimento backend, incluindo segurança, arquitetura em camadas, documentação de APIs e testes automatizados.

## 🚀 Funcionalidades

- Cadastro e autenticação de usuários.
- Criptografia de senhas com BCrypt.
- Geração e validação de tokens JWT.
- Proteção de endpoints com Spring Security.
- CRUD completo de tarefas.
- Controle de propriedade das tarefas por usuário.
- Paginação na listagem de tarefas.
- Gerenciamento de status: `PENDENTE`, `EM_ANDAMENTO` e `CONCLUIDA`.
- Validação de dados com Bean Validation.
- Tratamento global de exceções.
- Documentação interativa com Swagger/OpenAPI.
- Testes automatizados com JUnit e Mockito.
- Containerização com Docker e Docker Compose.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Framework backend |
| Spring Web | Desenvolvimento da API REST |
| Spring Data JPA | Persistência de dados |
| Spring Security | Segurança e autenticação |
| PostgreSQL | Banco de dados relacional |
| JWT | Autenticação baseada em tokens |
| BCrypt | Hash de senhas |
| Swagger/OpenAPI | Documentação da API |
| Docker | Containerização |
| Docker Compose | Gerenciamento dos containers |
| Maven | Gerenciamento de dependências e build |
| JUnit 5 | Testes automatizados |
| Mockito | Simulação de dependências |
| Git | Controle de versão |

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades da aplicação.

- **Controller:** recebimento das requisições HTTP.
- **Service:** implementação das regras de negócio.
- **Repository:** comunicação com o banco de dados.
- **DTO:** transferência e validação de dados.
- **Security:** autenticação e autorização.
- **Config:** configurações da aplicação.
- **Exception:** tratamento de erros.

Fluxo simplificado de uma requisição:

```text
Cliente HTTP
     |
     v
Spring Security / JWT
     |
     v
Controller
     |
     v
Service
     |
     v
Repository
     |
     v
PostgreSQL
```

## 📌 Endpoints

### Usuários

| Método | Endpoint | Descrição | Autenticação |
|---|---|---|---|
| POST | `/usuarios` | Cadastrar usuário | Não |
| POST | `/usuarios/login` | Realizar login | Não |

### Tarefas

| Método | Endpoint | Descrição | Autenticação |
|---|---|---|---|
| POST | `/tarefas` | Criar tarefa | Sim |
| GET | `/tarefas` | Listar tarefas | Sim |
| GET | `/tarefas/{id}` | Buscar tarefa | Sim |
| PUT | `/tarefas/{id}` | Atualizar tarefa | Sim |
| DELETE | `/tarefas/{id}` | Excluir tarefa | Sim |

## 🔐 Segurança

A autenticação é realizada utilizando JWT (JSON Web Token).

Após realizar o login, o usuário recebe um token que deve ser enviado no cabeçalho das requisições aos endpoints protegidos:

```http
Authorization: Bearer SEU_TOKEN_JWT
```

As senhas são armazenadas utilizando BCrypt, e cada usuário possui acesso somente às suas próprias tarefas.

As credenciais do banco de dados e a chave de assinatura JWT são configuradas por meio de variáveis de ambiente, evitando o armazenamento de informações sensíveis no código-fonte.

## 📄 Paginação

A listagem de tarefas suporta paginação através do Spring Data JPA.

Exemplo de requisição:

```http
GET /tarefas?page=0&size=10
```

- `page`: número da página, começando em zero.
- `size`: quantidade de registros por página.

## 🐳 Executando com Docker

### Pré-requisitos

- Java 21
- Docker
- Docker Compose
- Git

### 1. Clonar o repositório

```bash
git clone https://github.com/RafaePereira17/taskmanager-api.git
cd taskmanager-api
```

### 2. Configurar as variáveis de ambiente

Crie um arquivo `.env` utilizando o `.env.example` como referência.

```env
DB_PASSWORD=sua_senha_do_banco
JWT_SECRET=sua_chave_secreta
```

Utilize uma chave JWT aleatória e segura, com pelo menos 64 bytes.

No Windows, configure também as variáveis no terminal PowerShell, utilizando os mesmos valores definidos no arquivo `.env`:

```powershell
$env:DB_PASSWORD = "sua_senha_do_banco"
$env:JWT_SECRET = "sua_chave_secreta"
```

### 3. Criar o volume do banco de dados

```bash
docker volume create dados-taskmanager
```

O volume permite manter os dados do PostgreSQL mesmo após a remoção dos containers.

### 4. Inicializar o PostgreSQL

```bash
docker compose up -d --wait postgres
```

### 5. Gerar o arquivo JAR

Windows:

```powershell
.\mvnw.cmd clean package
```

Linux ou macOS:

```bash
./mvnw clean package
```

### 6. Inicializar a aplicação

```bash
docker compose up -d --build
```

### 7. Verificar os containers

```bash
docker compose ps
```

A aplicação estará disponível em:

```text
http://localhost:8080
```

### Encerrar a aplicação

```bash
docker compose down
```

## 📚 Documentação da API

A documentação interativa está disponível através do Swagger UI.

Com a aplicação em execução, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

O Swagger permite visualizar os endpoints, consultar os parâmetros das requisições e testar as funcionalidades da API.

Para acessar os endpoints protegidos:

1. Cadastre um usuário.
2. Realize o login.
3. Copie o token JWT retornado.
4. Clique em `Authorize` no Swagger.
5. Informe o token e execute as requisições.

## 🧪 Testes automatizados

O projeto utiliza JUnit 5 e Mockito para testar as regras de negócio da camada de serviço.

Os cenários testados incluem:

- Criação de tarefas.
- Busca de tarefas.
- Atualização de tarefas.
- Exclusão de tarefas.
- Tratamento de tarefas inexistentes.
- Associação de tarefas ao usuário autenticado.

As dependências externas da camada de serviço são simuladas utilizando mocks, permitindo testar as regras de negócio de maneira isolada.

Para executar a suíte completa de testes, mantenha o PostgreSQL em execução e as variáveis de ambiente configuradas.

Windows:

```powershell
.\mvnw.cmd test
```

Linux ou macOS:

```bash
./mvnw test
```

## 📈 Status do projeto

A versão inicial da API está implementada, documentada, testada e containerizada.

### Melhorias futuras

- Deploy em ambiente de nuvem.
- Implementação de CI/CD com GitHub Actions.
- Ampliação da cobertura de testes.
- Monitoramento e observabilidade.

## 👨‍💻 Autor

Rafael Pereira

Estudante de Análise e Desenvolvimento de Sistemas, com foco em desenvolvimento backend utilizando Java e Spring Boot.