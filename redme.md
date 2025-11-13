## 👥 Integrantes

- **Victor Alves de Souza** - RM: 555761
- **Pietro Vitor Pezzente** - RM: 557283
- **Paulo henrique Monteiro Golovanevsky** - RM: 555300

---

# SkillMind
**Plataforma de capacitação tecnica  para o profissional do futuro**

---

##  O Problema

O mercado de trabalho passa por transformações aceleradas devido à automação, inteligência artificial e novas tecnologias. Profissionais enfrentam o risco de obsolescência de suas habilidades, enquanto novas oportunidades surgem em campos emergentes.

**Desafios identificados:**
- Dificuldade em identificar quais competências desenvolver
- Falta de direcionamento para trilhas de aprendizado adequadas
- Ausência de acompanhamento estruturado de progresso

---

##  Solução Proposta

A **SkillMind API** é uma plataforma que possibilita:

- Cadastro e gestão de usuários
- Criação e listagem de trilhas de aprendizado
- Inscrição de usuários em trilhas e acompanhamento de progresso

A aplicação apoia os **ODS 4 (Educação de Qualidade)**, **8 (Trabalho Decente e Crescimento Econômico)**, **9 (Indústria, Inovação e Infraestrutura)** e **10 (Redução das Desigualdades)**.

---

## Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|-------------|--------|------------|
| Java | 17     | Linguagem principal |
| Spring Boot | 3.3.5  | Framework principal |
| Spring Data JPA | 3.2.5  | Persistência de dados |
| Spring Validation | 3.2.5  | Validação de dados |
| Spring Security | 3.2.5  | Segurança das APIs |
| H2 Database | 2.2.x  | Banco de dados em memória |
| Springdoc OpenAPI | 2.5.0  | Documentação Swagger |
| Maven | 3.9.x  | Gerenciamento de dependências |

---

##  Configuração do Banco de Dados

**Banco:** H2 (em memória)  
**Arquivo:** `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:h2:mem:skillminddb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

**Acesse o console H2:**
```
http://localhost:8080/h2-console
```

**Credenciais:**
```
JDBC URL: jdbc:h2:mem:skillminddb
Username: sa
Password: (deixar em branco)
```

 **Importante:** O banco H2 em memória **perde todos os dados** ao parar a aplicação.

---

## Como Executar o Projeto
```bash
# Clonar o repositório
git clone https://github.com/PauloGolovanevsky/SkillMind.git
cd skillmind-api

# Instalar dependências
mvn clean install

# Executar a aplicação
./mvnw spring-boot:run
```

A aplicação ficará disponível em:
```
http://localhost:8080
```

---

##  Documentação da API

### Swagger UI
Documentação interativa disponível em:
```
http://localhost:8080/swagger-ui.html
```

---

##  Endpoints Principais

### Usuários (`/api/users`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/users` | Criar usuário |
| GET | `/api/users` | Listar todos |
| GET | `/api/users/{id}` | Buscar por ID |
| PUT | `/api/users/{id}` | Atualizar |
| DELETE | `/api/users/{id}` | Remover |

### Trilhas (`/api/learning-paths`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/learning-paths` | Criar trilha |
| GET | `/api/learning-paths` | Listar todas |
| GET | `/api/learning-paths/{id}` | Buscar por ID |
| PUT | `/api/learning-paths/{id}` | Atualizar |
| DELETE | `/api/learning-paths/{id}` | Remover |

### Inscrições (`/api/enrollments`)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/enrollments` | Criar inscrição |
| GET | `/api/enrollments/user/{userId}` | Listar por usuário |
| PATCH | `/api/enrollments/{id}/progress` | Atualizar progresso |
| DELETE | `/api/enrollments/{id}` | Remover |

---

##  Exemplos de Requisição

### Criar Usuário (POST)

**URL:** `http://localhost:8080/api/users`

**Body:**
```json
{
  "name": "Maria Silva",
  "email": "maria@email.com",
  "phone": "11987654321",
  "professionalGoal": "Transição para Data Science"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "name": "Maria Silva",
  "email": "maria@email.com",
  "phone": "11987654321",
  "professionalGoal": "Transição para Data Science",
  "createdAt": "2025-11-12T14:30:00",
  "updatedAt": "2025-11-12T14:30:00"
}
```

---

### Atualizar Usuário (PUT)

**URL:** `http://localhost:8080/api/users/1`

**Body:**
```json
{
  "name": "Maria Silva Santos",
  "email": "maria@email.com",
  "phone": "11999887766",
  "professionalGoal": "Especialização em Machine Learning"
}
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "name": "Maria Silva Santos",
  "email": "maria@email.com",
  "phone": "11999887766",
  "professionalGoal": "Especialização em Machine Learning",
  "createdAt": "2025-11-12T14:30:00",
  "updatedAt": "2025-11-12T16:00:00"
}
```

---

### Criar Trilha (POST)

**URL:** `http://localhost:8080/api/learning-paths`

**Body:**
```json
{
  "title": "Python para Data Science",
  "description": "Aprenda Python do zero focado em análise de dados",
  "category": "Tecnologia",
  "durationHours": 60,
  "level": "Iniciante",
  "active": true
}
```

---

### Criar Inscrição (POST)

**URL:** `http://localhost:8080/api/enrollments`

**Body:**
```json
{
  "userId": 1,
  "learningPathId": 1
}
```

---

## Como Testar a API

### Opção 1: Swagger UI (Recomendado)
1. Acesse: `http://localhost:8080/swagger-ui.html`
2. Escolha um endpoint
3. Clique em "Try it out"
4. Preencha os dados
5. Clique em "Execute"

### Opção 2: Postman
1. Baixe: https://www.postman.com/downloads/
2. Crie uma requisição POST
3. Configure:
    - URL: `http://localhost:8080/api/users`
    - Headers: `Content-Type: application/json`
    - Body: Cole o JSON de exemplo
4. Clique em "Send"



---

##  Arquitetura do Projeto
```
Controller > Service > Repository > Database
```

| Camada | Responsabilidade |
|--------|------------------|
| **Controller** | Recebe e responde requisições HTTP |
| **Service** | Contém as regras de negócio |
| **Repository** | Acesso e manipulação dos dados (JPA) |
| **Exception** | Tratamento centralizado de erros |

---



