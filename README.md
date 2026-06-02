# FrotaLux — Sistema de Controle de Frota

Projeto Spring Boot implementando 6 tópicos avançados de engenharia de software.

## Como executar

### 1. Subir a infraestrutura
```bash
docker-compose up -d
```

### 2. Configurar o Vault (Tópico 3)
```bash
bash vault-init.sh
```

### 3. Executar a aplicação
```bash
mvn spring-boot:run
```

Acesse: http://localhost:8083/caminhao

**Atenção:** Todas as rotas exigem o header `X-API-KEY`.  
Chaves válidas: `cco123`, `azul123`, `frota2026`

---

## Tópicos implementados

| # | Tópico | Onde ver no código |
|---|--------|--------------------|
| 1 | **Microsserviços / WebFlux** | Arquitetura modular por pacote; pronto para extrair em MS com WebFlux |
| 2 | **Kafka (Mensageria)** | `KafkaConfig`, `FrotaEventListener`, `FrotaKafkaConsumer` |
| 3 | **Vault / API Keys** | `ApiKeyInterceptor`, `WebConfig`, `vault-init.sh` |
| 4 | **Eventos Assíncronos** | `@EnableAsync`, `CaminhaoSalvoEvent`, `FrotaEventListener` |
| 5 | **Transações Distribuídas (Saga)** | `SagaOrchestrator` — padrão Choreography via Kafka |
| 6 | **Resiliência (Resilience4j)** | `@CircuitBreaker`, `@Retry` em `CaminhaoService.buscarMarca()` |

---

## Rotas disponíveis

| Rota | Método | Descrição |
|------|--------|-----------|
| `/caminhao` | GET | Lista caminhões |
| `/caminhao/formulario` | GET | Formulário novo caminhão |
| `/caminhao/formulario/{id}` | GET | Formulário editar caminhão |
| `/caminhao/salvar` | POST | Salva caminhão |
| `/caminhao/delete/{id}` | GET | Exclui caminhão |
| `/marca` | GET | Lista marcas |
| `/marca/formulario` | GET | Formulário marca |
| `/marca` | POST | Cadastra marca |
| `/marca` | PUT | Atualiza marca |
| `/marca` | DELETE | Exclui marca |
| `/actuator/health` | GET | Health check + Circuit Breakers |
