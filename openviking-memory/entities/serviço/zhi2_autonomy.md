# zhi2-autonomy（实体记录）
zhi2-autonomy é o backend Java Spring Boot do sistema V2H5 de gestão imobiliária suzhou-yuanqu-benefit, com APIs de autonomia, decisão e publicidade.

## Implantação e Nacos
- Executa na porta 9606 e registra no Nacos como `zhi2-autonomy` em `192.168.1.129:9606`.
- Usa o namespace Nacos `suzhou-yuanqu-benefit` para descoberta e configuração, perfil Spring dev e `nacos.dev.zhi.com`.
- Credenciais do Nacos são referenciadas em `viking://~/privacy/credential/nacos-taicang-dev`.
- Em 2026-12-08, após recompilação, 9606 reiniciou com sucesso em 18,7s e registrou-se em `suzhou-yuanqu-benefit`; 9605 zhi2-maintenance permaneceu normal.
- Em 2026-12-08, o Nacos mostrou instâncias saudáveis `192.168.1.129:9606` e a antiga `172.10.12.20:9606`; conforme o handover, o usuário ficou responsável por tirar instâncias de outros ambientes do ar.

## Inicialização local e Redis
- Objetivo de 2026-12-09: iniciar localmente na 9606, registrar em `wuxi-xishan-benefit` (`nacos.dev.zhi.com:8848`) e testar a visibilidade de `decisionId=2130548898501509120` para diagnosticar “implantado mas ainda errado”.
- O `shared-redis.yml` do Nacos forçou `spring.redis.port=6379`; `--spring.redis.port`, `-Dspring.redis.port` e `SPRING_APPLICATION_JSON` falharam como overrides; `192.168.1.100:6379` estava inalcançável, enquanto `16379` estava aberto.
- Um portproxy `127.0.0.1:6379 -> 192.168.1.100:16379` foi adicionado e verificado em 2026-12-09; o host `redis` passou a apontar para `127.0.0.1`.
- Uma resposta curl foi HTTP 200 com `decisionRangeIds:[]`; a suspeita era lógica ou instância dev antiga, exigindo checar reinício do jar e roteamento do gateway para a 9606 antiga.
- A restrição anterior era não alterar a configuração compartilhada do Nacos porque `wuxi-xishan-benefit` é dev compartilhado; não havia redis-server/docker local; o host `192.168.1.100 redis` deveria ser revertido se não fosse usado.

## Links profundos de publicidade
- `PublicityMaintenanceCallBackServiceImpl.java` envia mensagens de conclusão com `sourceType=MAINTENANCE`, `sourceId=publicityInfo.publicityId` e stage obtido por `getMaintenanceStage(publicityType)`.
- Para a etapa G (orçamento estimado), `msgUrl` é `/pages_sinking_fund/detail?applyId={applyNo}&stage=G`; `applyNo` é `relBusinessCode` (número da solicitação).
- Para orçamento/contas finais, `msgUrl` é `/pages_sinking_fund/apply-list?projectId={projectId}&stage={stage}` (`PublicityMaintenanceCallBackServiceImpl.java:85`); `projectId` é `relBusinessId` porque, após 2021, `relBusinessCode` deixou de ser ID de projeto (`PublicityApiImpl#listByStage`).

## Repositório, API e correções
- `/v2.0/autonomy/publicity/owner/listProjectApply` é chamado pelo Feign `RemoteMaintenanceOwnerService.listProjectApplyByProjectId(Long)` em `PublicityOwnerServiceImpl.java:114`; o gateway 8201 exige assinatura/token e o acesso direto sem token retornou HTTP 401 `令牌不能为空`. Em 2026-12-08, o acesso direto 9606 a `listProjectApply?projectId=156` mudou de 404 nativo para HTTP 400 de negócio `{"code":500,"msg":"服务器异常","data":null}`; o HAR do gateway 8201 mostrou `x-proxy-url` para `http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156`, roteando para instância remota antiga que retornava 404; requisições repetidas retornaram `{"code":500,"msg":"内部服务器错误"}`.
- Em 2026-12-08, o commit `f1624174` (tarefa 1641) adicionou `remotePropertyContractService.getById()` em `OwnerCommitteeVersionServiceImpl.java:1307`, mas a interface Feign `RemotePropertyContractService` não tinha o método; o erro já existia no branch `yuanqu`. Correção mínima: adicionar `getById` em `RemotePropertyContractService.java`, alinhado a `GET /v2.0/property/propertyContract/{id}`, e fallback correspondente em `RemotePropertyContractFallbackFactory.java`, sem alterar o chamador.
- Em 2026-12-08, `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests` terminou em `BUILD SUCCESS` (18 módulos) e o jar foi reconstruído às 14:33. O submódulo fica em `D:\repository\estate-manage\zhi2-autonomy` e é o backend de decisões/votações com serviços como `APPDecisionServiceImpl`, `DecisionPlayerService` e `DecisionResponseServiceImpl`; em 2026-12-09, estava em detached HEAD no commit `38d71a9b`, com o repositório pai limpo e sem alterações não commitadas. Últimos 3 commits: `38d71a9b` (12-09, `fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId`), `a3c6c6ee` (12-03, 表决详情楼幢号模糊搜索) e `3b22e560` (12-02, 业委会选举委员数校验与文案).
- O commit `38d71a9b` alterou 2 arquivos (+54/-6): `DecisionView.java:126` passou a ter `List<Long> decisionRangeIds` para o backend verificar o intervalo sem confiar no `decisionRangeId` do frontend; `APPDecisionServiceImpl.java:990` adicionou `selfDecisionRangeIds(decisionId)`, que usa o `idNumber` do login, consulta em `t_decision_player` os registros da pessoa na votação e coleta `decisionRangeId`, retornando lista vazia (fail-closed) se não houver login, ID vazio, consulta vazia ou exceção. Em `:425` e `:456`, o intervalo da autoverificação substitui o `decisionRangeId` do frontend; com intervalo vazio, a lista é definida como vazia e a execução retorna. A investigação aponta esse fail-closed como causa provável de “决策记录/表决记录没了”; a lógica antiga usava o `rangeId` do frontend, agora ignorado.
- `DecisionPlayerService.java:31` define `listByIdNumberAndDecisionId(String idNumber, Long decisionId)`, implementado em `DecisionPlayerServiceImpl.java:52-58`: cria `DecisionPlayer`, define `idNumber`, `theState=DataConstants.TheState.VALID` e `decisionId`, e chama `decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer)`. Usos: `APPDecisionServiceImpl.java:1005-1011` reúne `decisionRangeId` dos players (vazio se não houver); `DecisionResponseServiceImpl.java:186-193` (v1 do cálculo de peso) verifica se a resposta é da pessoa e, se não for, oculta a assinatura com `setSignature(null)`.

<!-- MEMORY_FIELDS
{
  "category": "serviço",
  "name": "zhi2_autonomy",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "version": 6,
  "source_extraction_ids": [
    "628439d85fbc46ea86b87b6d35c95bca",
    "afc8160e7b0e40aea72e912977b0ac1b"
  ],
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "serviço",
  "name": "zhi2_autonomy",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "version": 6,
  "source_extraction_ids": [
    "628439d85fbc46ea86b87b6d35c95bca",
    "afc8160e7b0e40aea72e912977b0ac1b"
  ],
  "memory_type": "entities"
}
-->