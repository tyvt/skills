# VisitLogServiceImpl（实体记录）

Implementação das estatísticas de visitas no backend 苏住房 (service-expand), com inserção síncrona na tabela principal e Redis apenas para contagem PV/UV.

## Arquitetura
- Arquivo: `D:\repository\苏住房后端\service-expand\service-expand-server\src\main\java\com\zhishu\article\visitLog\service\impl\VisitLogServiceImpl.java`; classe `VisitLogServiceImpl implements VisitLogService`.
- Desenho declarado: INSERT síncrono na tabela principal + Redis apenas para contagem PV/UV + reconstrução preguiçosa quando a chave falta + deduplicação de UV no banco + renovação de TTL de 1 dia.
- Sem fila, worker, reconciliação agendada nem Bloom filter; todas as operações usam try-catch e não lançam erro.
- Constantes: `PV_KEY = "visit:pv:%s:%s"`, `UV_KEY = "visit:uv:%s:%s"`, `GATE_KEY = "visit:pv:gate:%s:%s:%s"`, `REBUILD_LOCK = "visit:rebuild:lock:%s:%s"`, `GATE_SECONDS = 60L`.
- Configuração: `${visit.stat.enabled:true}` controla a estatística e `${visit.count.ttl.seconds:86400}` define o TTL padrão em segundos.

## Comportamento
- `rebuildIfMissing(Integer bizType, Long bizId)`: verifica EXISTS das chaves PV e UV, usa lock Redisson em `REBUILD_LOCK`, repete a verificação dentro do lock, consulta `visitLogMapper.countByBiz` e grava pv/uv no Redis com TTL.
- `insertOnce(Integer bizType, Long bizId, Integer userType, Long userId)`: gera `traceId` UUID sem hífens, deduplica via `countByTrace` e insere linha `VisitLog` com `visitTime` atual.
- `resolveUserFromAccessToken()`: obtém o usuário do JWT em `Authorization` como fallback no caminho 8165→9610, quando a requisição não passa pelo gateway e o HeaderInterceptor não tem sessão Redis.
- Injeções: `VisitLogMapper`, `RedisService`, `StringRedisTemplate` e `RedissonClient` opcional (`@Autowired(required = false)`).

<!-- MEMORY_FIELDS
{
  "category": "Tecnologia de backend imobiliário",
  "name": "visit_log_backend",
  "source_extraction_id": "93ad69bccd4042418f3e3e82afa176e6",
  "version": 1,
  "memory_type": "entities"
}
-->