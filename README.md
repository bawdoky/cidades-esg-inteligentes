# Projeto - Cidades ESGInteligentes

API demo em **Spring Boot (Java 17)** com **H2 em memória** para desenvolvimento e **PostgreSQL** para *staging/prod*, conteinerizada com **Docker** e orquestrada via **Docker Compose**. Pipeline **Azure DevOps** para CI/CD.

## Como executar localmente com Docker

```bash
# gerar o jar
./mvnw clean package -DskipTests

# build e subir apenas a aplicação (perfil dev usa H2)
docker build -t cidades-esg:dev .
docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=dev cidades-esg:dev

# endpoints
curl http://localhost:8080/api/health
curl http://localhost:8080/api/cities
```

Ou com **Compose** (staging com Postgres):

```bash
cp .env.example .env
docker compose up -d --build
curl http://localhost:8080/api/health
```

## Pipeline CI/CD

Ferramenta: **Azure DevOps** (`azure-pipelines.yml`).

**Etapas**:
1. **Build & Test**: configura JDK17, executa `mvn clean package` com testes.
2. **Docker Build & Push**: `Docker@2` cria imagem e envia para registro (Docker Hub/ACR).
3. **Deploy Staging**: via `SSH@0` executa `docker compose up -d` em host de staging.
4. **Deploy Production**: idem para produção, com `PROFILE=prod`.

Pré‑requisitos: service connection para o registro, endpoints SSH `staging-ssh` e `prod-ssh` e variável `registryUrl` apontando para o registro.

## Containerização

**Dockerfile** multi‑stage (Maven build + JRE). `SPRING_PROFILES_ACTIVE` por variável de ambiente.

**Compose** sobe **app + Postgres** com rede, volume `esgdb_data` e variáveis via `.env`.

## Prints do funcionamento

Inclua prints do Azure DevOps (build, testes, deploy) e das URLs /api/health em staging e produção. Um modelo de evidências também está no PPT em `docs/`.

## Tecnologias utilizadas

- Java 17, Spring Boot 3
- Spring Web, Spring Data JPA
- H2 (dev) e PostgreSQL (staging/prod)
- Maven
- Docker, Docker Compose
- Azure DevOps (CI/CD)

## Estrutura

```
cidades-esg-inteligentes/
├── Dockerfile
├── docker-compose.yml
├── azure-pipelines.yml
├── src/
├── .env.example
├── README.md
└── docs/
```

## Perfis

- `dev`: H2 em memória (sem banco externo).
- `staging`/`prod`: PostgreSQL via Compose/variáveis.

---

### Checklist de Entrega

- [ ] Projeto compactado em .ZIP com estrutura organizada  
- [ ] Dockerfile funcional  
- [ ] docker-compose.yml com app+db, volumes, rede e variáveis  
- [ ] Pipeline com etapas de build, teste e deploy (staging e produção)  
- [ ] README.md com instruções e prints  
- [ ] Documentação técnica com evidências (PDF ou PPT)  
- [ ] Deploy realizado em staging e produção
