# zhi2-autonomy
zhi2-autonomy is a Java Spring Boot backend service in the 园区V2H5 (suzhou-yuanqu-benefit) system providing autonomy, decision, and publicity APIs.

## Implantação
- Em 2026-12-08, o serviço rodava na porta 9606 e registrou-se no Nacos como `zhi2-autonomy` em `192.168.1.129:9606`.
- Usa o namespace Nacos `suzhou-yuanqu-benefit` para descoberta e configuração, o perfil Spring dev e o endereço `nacos.dev.zhi.com`.
- As credenciais do Nacos ficam em `viking://~/privacy/credential/nacos-taicang-dev`.
- Em 2026-12-08, após a recompilação, o zhi2-autonomy na porta 9606 reiniciou com sucesso em 18,7s e registrou-se no namespace `suzhou-yuanqu-benefit`; o zhi2-maintenance na porta 9605 permaneceu normal.
- Em 2026-12-08, o Nacos mostrava duas instâncias saudáveis: `192.168.1.129:9606` e a instância antiga `172.10.12.20:9606`; segundo o handoff, o usuário era responsável por tirar instâncias de outros ambientes do ar.

## Publicity Deep Links
- `PublicityMaintenanceCallBackServiceImpl.java` pushes finished messages with `sourceType=MAINTENANCE`, `sourceId=publicityInfo.publicityId`, and a stage from `getMaintenanceStage(publicityType)`.
- For stage G (概算), the msgUrl is `/pages_sinking_fund/detail?applyId={applyNo}&stage=G`, where applyNo is `relBusinessCode` (the application number).
- For budget/final stages, the msgUrl is `/pages_sinking_fund/apply-list?projectId={projectId}&stage={stage}` (set at `PublicityMaintenanceCallBackServiceImpl.java:85`); projectId comes from `relBusinessId` because `relBusinessCode` stopped being the project ID after 2021 (see `PublicityApiImpl#listByStage`).

## APIs e dependências
- Em 2026-12-08, o endpoint `/v2.0/autonomy/publicity/owner/listProjectApply` chamava a manutenção pelo cliente Feign `RemoteMaintenanceOwnerService.listProjectApplyByProjectId(Long)` em `PublicityOwnerServiceImpl.java:114`.
- O gateway 8201 exige assinatura/token; chamadas diretas sem esses dados retornam HTTP 401 com `令牌不能为空`.
- Em 2026-12-08, uma chamada direta à porta 9606 para `listProjectApply?projectId=156` mudou de 404 nativo do Spring para HTTP 400 com resposta de negócio `{"code":500,"msg":"服务器异常","data":null}`.
- Em 2026-12-08, o HAR no gateway 8201 mostrou `x-proxy-url` para `http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156`; o gateway fazia rodízio para a instância remota antiga e devolvia 404, enquanto tentativas repetidas devolviam `{"code":500,"msg":"内部服务器错误"}`.

## Correção de compilação
- Em 2026-12-08, o commit `f1624174` (tarefa 1641) adicionou em `OwnerCommitteeVersionServiceImpl.java:1307` a chamada `remotePropertyContractService.getById()`, mas a interface Feign `RemotePropertyContractService` não tinha esse método; o erro era preexistente no branch 园区.
- A correção mínima adicionou `getById` em `RemotePropertyContractService.java`, alinhada ao endpoint existente `GET /v2.0/property/propertyContract/{id}`, e adicionou o fallback correspondente em `RemotePropertyContractFallbackFactory.java`, sem alterar chamadores.
- Em 2026-12-08, `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests` terminou em `BUILD SUCCESS` com 18 módulos aprovados, e o jar foi reconstruído às 14:33.

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_autonomy",
  "source_extraction_id": "b1e208621baf45149e284589d8013ae4",
  "version": 3,
  "memory_type": "entities"
}
-->