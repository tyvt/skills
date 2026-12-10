# ListProjectApply do C-end de Yuanqu（记录）


# ListProjectApply do C-end de Yuanqu
Cadeia, comportamento e diagnóstico do endpoint de publicação de orçamento estimado usado pelo C-end de Yuanqu.

## Cadeia de chamadas
- O frontend `园区V2H5` chama `GET /v2.0/autonomy/publicity/owner/listProjectApply` com `projectId`; o comentário no código registra `/autonomy/publicity/owner/listProjectApply`.
- `PublicityOwnerController` mapeia a classe `/v2.0/autonomy/publicity/owner` e o método `@GetMapping("/listProjectApply")`.
- `PublicityOwnerServiceImpl.listProjectApply` chama o maintenance por Feign via `remoteMaintenanceOwnerService.listProjectApplyByProjectId(projectId)`.
- No maintenance, `MiniAppController` mapeia `/v2.0/maintenance/miniapp/` e `@GetMapping("/owner/listProjectApplyByProjectId")`, reaproveitando `maintenanceApplyService.listProjectApply(projectId, null)` para filtros de categoria, fim da publicação e aprovação em votação.
- O código hop1-hop8 foi escrito para o branch Huishan, onde `MfAccountAuthHelper` existe; no branch Yuanqu esse helper não existe e a lógica foi adaptada.

## Comportamento e mapeamento
- `listProjectApplyByProjectId` não exige `@RequiresPermissions`, usa login do proprietário e retorna lista vazia sem exceção quando `projectId` está vazio, o projeto não existe ou o `complexCode` visível do usuário não contém o `complexCode` do projeto.
- O endpoint retorna `OwnerProjectApplyVo` com `maintenanceApplyNo`, `maintenanceName`, `sortName`, `facilityName` e outros campos.
- No mapeamento para `OwnerProjectApplyVo`, `displayState` é normalizado para `"inProgress"` e `applyTime` usa `createTime`, porque a entidade não tem campos correspondentes.
- No branch Yuanqu, a autenticação equivalente usa `SecurityUtils.getUserId()` e `remoteCtUserService.getByUserId(userId.toString())`, sem `MfAccountAuthHelper`.
- Para buscar casas, Yuanqu usa `RemoteHouseService.pageByCertNumber(..., certNumber)`; Huishan usava `remoteHouseService.pageByCertNumber(1, Integer.MAX_VALUE, idNumber).getRows()`.

## Integrações e pacotes
- Em Yuanqu, `RemoteHouseService` vem de `com.zhishu.building.api.house`; em Huishan vem de `com.zhishu.property.api.house`.
- `HouseCertVo` continua em `com.zhishu.property.api.house.domain` e `pageByCertNumber` retorna `PageResult<HouseCertVo>`.
- O backend fica em `D:\repository\estate-manage`; `bootstrap.yml` do autonomy define porta 9606, aplicação `zhi2-autonomy`, perfil ativo `dev`, Nacos `nacos.dev.zhi.com`, namespace `suzhou-yuanqu-benefit`, usuário `nacos` e senha guardada no cofre de credenciais.
- No Nacos, a instância saudável de `zhi2-autonomy` é `172.10.12.20:9606` e a do common-gateway é `172.10.12.20:8080`.
- Os IPs locais são `192.168.1.129` e `172.27.48.1`; `172.10.12.20` não é local.

## Diagnóstico do 404
- No diagnóstico inicial, a máquina local não executava serviços Java (`jps` mostrava apenas `Jps`) e sim apenas processos node; a porta 8090 servia a página frontend e a 8848 não tinha Nacos local.
- O caminho do frontend estava correto; o 404 inicial ocorria porque o serviço autonomy local não estava iniciado e a requisição ia para `172.10.12.20:9606` remoto, onde autonomy respondia 503.
- Em 2026-12-08, com processos Java locais ativos, o log registrou `FeignException$NotFound` em `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` às 17:10:32.620+08:00, com `path` `/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId`.
- A exceção passou por `PublicityOwnerServiceImpl.listProjectApply` em `PublicityOwnerServiceImpl.java:114` e `PublicityOwnerController.listProjectApply` em `PublicityOwnerController.java:43`, e autonomy retornou `{"code":500,"msg":"系统异常"}`.
- Commits relacionados: `58b8e44` (bug 6925: uma publicação de orçamento ainda não concluída podia ser aberta e mostrava erro de rede) e `c3c8330` (bug 6927: a explicação da publicação não aparecia nos detalhes da publicação de orçamento).


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "endpoint",
  "name": "list_project_apply",
  "source_extraction_id": "3de8e796bc944bdeb983257e54d18789",
  "version": 1,
  "memory_type": "entities"
}
-->