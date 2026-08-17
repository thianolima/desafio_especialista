# 🚀 Desafio Técnico — Software Engineer Especialista I

Plataforma distribuída para processamento assíncrono de análise de risco baseada em microsserviços e comunicação orientada a eventos.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.4-green)
![Maven](https://img.shields.io/badge/Maven-3-red)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![DynamoDB](https://img.shields.io/badge/DynamoDB-AWS-blue)
![SQS](https://img.shields.io/badge/SQS-AWS-yellow)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)


## 📦 Microsserviços

| Serviço | Porta | Banco | Responsabilidade |
|:---|:---:|:---:|:---|
| desafio-api | 8080 | DynamoDB | Orquestração |
| desafio-lista | 8084 | DynamoDB | Consulta às listas |
| desafio-motor | 8082 | MySQL | Cálculo do score |

---
## 🏛️ Arquitetura da Solução

```mermaid
flowchart TD

    CLIENTE[Cliente]

    API["desafio-api<br/>(Orquestrador)"]

    LISTA["desafio-lista<br/>(Listas)"]

    MOTOR["desafio-motor<br/>(Motor de cálculo)"]

    DDB[(DynamoDB)]

    MYSQL[(MySQL)]

    CLIENTE -->|HTTP| API

    API -->|SQS| LISTA
    API -->|SQS| MOTOR

    LISTA --> DDB
    MOTOR --> MYSQL
```

## 🔄 Fluxo da Aplicação

1. Cliente envia requisição para iniciar a análise.
2. API registra o tracking inicial.
3. API envia comandos para as filas SQS.
4. Serviço Lista executa as validações.
5. Serviço Motor calcula o score.
6. Resultados retornam para a API.
7. API consolida o resultado final.
8. Cliente consulta o status da análise pelo id da analise.

---

## 🛠️ Stack Tecnológica

| Categoria        | Tecnologia        |
| ---------------- |-------------------|
| Linguagem        | Java 21           |
| Framework        | Spring Boot 3.5.4 |
| Build            | Maven             |
| Banco relacional | MySQL 8           |
| Banco NoSQL      | AWS DynamoDB      |
| Mensageria       | AWS SQS           |
| Containerização  | Docker            |
| Migrações        | Flyway            |
| Ambiente local   | LocalStack        |


---

## ▶️ Como Rodar o Projeto

```bash
# 1. Construir as imagens dos serviços
docker build --no-cache --build-arg MODULE_NAME=desafio-api -t desafio-api-image .
docker build --no-cache --build-arg MODULE_NAME=desafio-lista -t desafio-lista-image .
docker build --no-cache --build-arg MODULE_NAME=desafio-motor -t desafio-motor-image .

# 2. Subir todos os serviços
docker-compose up -d

# 3. Verificar status
docker-compose ps
```
**Ponto de atenção: Os micro serviços dependem do LocalStack e do MySQL, portanto, caso falhe a subida automatica dos mesmos pelo docker-compose, é necessário subir manualmente eles (api, motor, lista).


## 🚀 API 

### 1 - Criar uma nova análise de risco


```text
POST /analises
```

**Exemplo**

```bash
curl --request POST \
  --url http://localhost:8080/analises \
  --header 'Content-Type: application/json' \
  --data '{
    "cpf": "98765432100",
    "ip": "192.168.1.11",
    "deviceId": "9fe46310-ca5e-4dd8-943a-8ccc2da9c635",
    "tipoTransacao": "PIX",
    "valorTransacao": 450
  }'
```

---

### 2 - Consultar situação de uma análise

```text
GET /analises/{id}
```

**Exemplo**

```bash
curl --request GET \
  --url http://localhost:8080/analises/407f7da1-9f9f-4372-88c6-ced5398d8f93 \
  --header 'Content-Type: application/json'
```

---

## ⚙️ MOTOR (porta 8082)

### 1 - Inserir regra

```text
POST /regras
```

**Exemplo**

```bash
curl --request POST \
  --url http://localhost:8082/regras \
  --header 'Content-Type: application/json' \
  --data '{
    "tipoTransacao": "TED",
    "condicao": {
      "valorMinimo": 20000.01,
      "valorMaximo": 0,
      "emListaPermissiva": false,
      "emListaRestritiva": false
    },
    "acao": {
      "tipo": "SOMAR",
      "valor": 750
    }
  }'
```

---

### 2 - Alterar regra

```text
PUT /regras/{id}
```

**Exemplo**

```bash
curl --request PUT \
  --url http://localhost:8082/regras/300 \
  --header 'Content-Type: application/json' \
  --data '{
    "tipoTransacao": "PIX",
    "condicao": {
      "valorMinimo": 100,
      "valorMaximo": 300,
      "emListaPermissiva": false,
      "emListaRestritiva": false
    },
    "acao": {
      "tipo": "SOMAR",
      "valor": 100
    }
  }'
```

---

### 3 - Excluir regra

```text
DELETE /regras/{id}
```

**Exemplo**

```bash
curl --request DELETE \
  --url http://localhost:8082/regras/2 \
  --header 'Content-Type: application/json'
```

---

### 4 - Listar regras por tipo de transação

```text
GET /regras
```

**Exemplo**

```bash
curl --request GET \
  --url http://localhost:8082/regras \
  --header 'Content-Type: application/json'
```

---

## 🧪 Estratégia de Testes

Todos os microsserviços possuem uma suíte completa de testes unitários cobrindo as regras de negócio, cenários de sucesso, exceções e validações. 
A arquitetura foi projetada para concentrar a lógica de negócio na camada **Core**, permitindo que as regras sejam testadas de forma isolada, sem dependência de infraestrutura, banco de dados ou mensageria.

| Microsserviço | Testes |
|:---|---:|
| desafio-api | 158 |
| desafio-lista | 92 |
| desafio-motor | 165 |
| **Total** | **415** |

---


## 🏗️ Decisões Arquiteturais

### Por que DynamoDB no MS API?

**Decisão**: Usar DynamoDB para armazenar o tracking das análises na tabela `AnaliseRisco`.

**Justificativa**:
- **Velocidade**: Latência sub-milissegundos para consultas de status
- **Escalabilidade**: Capacidade de crescer sem necessidade de sharding manual
- **Auditoria**: Performance para registrar cada fase do processo sem impacto
- **Futuro**: Preparado para integração com DAX (cache distribuído) se necessário escalar ainda mais
- **Democratizacao**: Facilidade na democratizacao dos dados através do streams para outros serviços, caso necessário.

### 📌 Por que DynamoDB no MS Lista?

**Decisão**: Usar DynamoDB para Listas Permissivas e Restritas.

**Justificativa**:
- **Consultas rápidas**: Acesso direto via key-value, ideal para validações em tempo real
- **TTL automático**: Suporte nativo para expiração (30 dias), sem necessidade de jobs de limpeza
- **Eventual consistency**: Aceitável para dados de lista (coerência eventual é suficiente)
- **Escalabilidade horizontal**: Cresce com o volume de dados sem refatoração
- **Preparado para DAX**: Estrutura pronta para cache distribuído sem mudanças de código

### 📌 Por que MySQL no MS Motor?

**Decisão**: Usar MySQL para armazenar regras de negócio e processar cálculos.

**Justificativa**:
- **Queries complexas**: Regras dinâmicas requerem JOINs, agregações e cálculos relacionais
- **Transações ACID**: Garante integridade ao calcular scores
- **Flyway migrations**: Versionamento e evolução das regras de forma controlada
- **Flexibilidade**: Fácil adicionar novas regras e modificar lógica sem refatoração
- **Schema bem definido**: Estrutura clara para regras, pesos, ranges de score

### 📌 Por que SQS?

**Decisão**: Usar AWS SQS para comunicação entre microsserviços.

**Justificativa**:
- **Desacoplamento**: Serviços não precisam estar up ao mesmo tempo
- **Resiliência**: Retry automático em caso de falha, sem perda de mensagens
- **Escalabilidade**: Fila absorve picos de volume sem impacto nos serviços
- **Dead Letter Queue (DLQ)**: Falhas persistentes são capturadas para análise
- **Observabilidade**: DLQ integra facilmente com CloudWatch, Datadog, X-Ray
- **Sem latência crítica**: Análise de risco é assíncrona, não requer resposta imediata

### 📌 Por que a orquestração ficou centralizada?

**Decisão**: API é responsável por orquestrar todo o fluxo pois ela é a porta de entrada com o mundo externo e responsável por trackear todo o processo.

**Justificativa**:
- **Single Responsibility**: Cada serviço tem um papel bem definido (API = orquestra, Lista = consulta, Motor = calcula)
- **Auditoria centralizada**: Todas as fases registradas em um único lugar (`AnaliseRisco`)
- **Rastreabilidade**: Fácil auditar e debugar o fluxo completo
- **Coordenação simples**: Lógica de orquestração concentrada em um local
- **Escalabilidade**: Desacoplamento da orquestração permite que motor e lista escalem independentemente

### 📌 Por que o fluxo é assíncrono?

**Decisão**: Análise de risco é processada via filas (SQS), não em tempo real.

**Justificativa**:
- **Velocidade de resposta**: API retorna imediatamente ao cliente (operação foi aceita)
- **Resiliência**: Falhas em motor ou lista não derrubam a API
- **Escalabilidade**: Picos de requisições são absorvidos pela fila
- **Processamento background**: Motor pode processar regras complexas sem timeout
- **Observabilidade**: Cada etapa registrada, fácil investigar onde falhou
- **User experience**: Cliente consulta status via GET, padrão REST assíncrono bem conhecido


### 📌 Por que usar Log distribuido?
**Decisão**: Implementar log distribuído para rastrear eventos em diferentes microsserviços.

**Justificativa**:
- **Rastreabilidade**: Facilita a correlação de eventos entre serviços
- **Auditoria**: Permite auditoria detalhada de ações e decisões
- **Depuração**: Ajuda a identificar problemas em fluxos distribuídos
- **Observabilidade**: Integração com ferramentas de monitoramento e alertas


### 📌 Por que foi criado o campo Ativo na regra?
**Decisão**: Campo Ativo foi criado para permitir inativar uma regra por um determinado tempo ao em vez de exclui-la de maneira logica.


### 📌 Por que a regra não exclui fisicamento do banco de dados?
**Decisão**: Implementar exclusão lógica de regras é para garantir o historico e tre rastreabilidade para uma auditoria futura.


### 📌 Por que não validar o CPF?
**Decisão**: Não foi implementado a validação de CPF unicamente para faciltiar a carga de dados para testes na aplicação, porem pensando na viabilidade do negocio isso é um item indispensavel de se implementar antes de subir para produção.


## 👨‍💻 Autor

**Thiano Pereira Lima**  
Email Pessoal: thianolima@hotmail.com
Email Corporativo: thiano.lima@itau-unibanco.com.br
"# desafio_especialista" 
