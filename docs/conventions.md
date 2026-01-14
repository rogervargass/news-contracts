# Convenções de Eventos (v1)

## Envelope padrão
Todo evento deve seguir o formato:
- eventType
- metadata
- actor
- data

### Metadata
- eventId: UUID
- eventVersion: inteiro (começa em 1)
- occurredAt: ISO-8601
- producer: nome do serviço (ex: post-service)
- correlationId: UUID correlacionando toda a requisição
- traceId/spanId: valores do tracing (quando disponível)

## Correlation ID
Header padrão: `X-Correlation-Id`
- Se não vier, o gateway deve gerar
- Deve ser propagado em chamadas HTTP e na publicação em Kafka
