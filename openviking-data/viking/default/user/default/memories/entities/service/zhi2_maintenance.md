# zhi2-maintenance
zhi2-maintenance é um serviço backend Java Spring Boot do sistema 园区V2H5 que fornece APIs de manutenção e interfaces de proprietário para miniapp.

## Implantação
- Em 2026-12-08, executava na porta 9605 e registrou-se no Nacos como `zhi2-maintenance` em `192.168.1.129:9605`, `DEFAULT_GROUP`, namespace `suzhou-yuanqu-benefit`.
- Usava Spring profile `dev`; o jar local `zhi2-maintenance-server.jar` foi construído em 2026-12-08 14:22.

## Endpoints
- `MiniAppController.java` em `zhi2-maintenance-server` mapeia `/v2.0/maintenance/miniapp/` e expõe `GET /owner/listProjectApplyByProjectId` (linhas 112-113) com parâmetro Long `projectId`; em 2026-12-08 `projectId=64162` retornou HTTP 200, `code=200` e `data=[]`.
- `RemoteMaintenanceOwnerService.java` em `zhi2-maintenance-api` declara `GET /miniapp/owner/listProjectApplyByProjectId` (linhas 22-23), retornando `JsonResult<List<OwnerProjectApplyVo>>` com `projectId: Long`.
- Em 2026-12-08, uma chamada direta com `projectId=156` retornou HTTP 400 com erro `维修项目不存在`, confirmando endpoint existente e que 156 não era projeto de manutenção válido; a conta de teste `13451970351` usou esse mesmo projectId.
- `MiniAppController.java` também expõe `GET /owner/selectMaintenanceProjectPage` (linhas 223-228) e `GET /owner/selectMaintenanceApplyPage` (linhas 166-172), ambos com parâmetro obrigatório `houseCode`.
- Em 2026-12-08, consultas diretas com `houseCode H320571000211980` retornaram `total=0` tanto para projetos quanto para solicitações de manutenção.

## Comportamento do serviço
- `MiniAppController.java:109,117,147` indica que o endpoint não lança exceção, reutiliza `listProjectApply` para filtros de categoria,公示 e表决, mapeia campos brutos, evita exceção com pré-consulta do projeto e chama `maintenanceApplyService.listProjectApply(projectId, null)`.
- `MaintenanceApplyController.java:49-52` expõe `GET /listProjectApply` com `id` e `keyWord` opcional e delega para `maintenanceApplyService.listProjectApply(projectId, keyWord)`; `MaintenanceApplyService.java:45` declara esse método.
- `MaintenanceApplyServiceImpl.java:212-246` valida o projeto, lança `ServiceException("维修项目不存在")` se ausente, obtém categorias e subcategorias via `remoteFacilityDefinitionService.getAllSubDefinition(sortId)` e inclui o `sortId` do projeto.
- A consulta filtra aplicações do mesmo `complexCode`, `sortIds`, `maintenanceProjectCode` nulo, `bizState=FINISHED`, `theState=VALID`, `keyWord` em `maintenanceApplyNo` ou `maintenanceName` e, para `declareType` de emergência, somente o mesmo `declareType`.
- Para `declareType` comum, o serviço chama `filterPublicity` e `filterDecision`; quando `applyList` está vazio, retorna lista vazia antes desses filtros.

## Configuração e integração
- Usava Dameng com driver `dm.jdbc.driver.DmDriver` e URL `jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_MAINTENANCE`, `compatibleMode=oracle`, `columnNameUpperCase=false` e `keyWords=MODEL`.
- Configuração SMTP: host `smtp.ym.163.com`, `licenseUrl https://zhishu.vip`, `url http://192.168.1.137:8887/EstateManagement` e host `192.168.1.12`.
- Em 2026-12-08, o host DM resolveu localmente para `172.9.4.1` com DNS `192.168.1.80` e ping bem-sucedido, mas a RPC do agente dbx expirou na conexão, então a verificação passou para o fluxo do navegador.
- Em 2026-12-08, uma chamada Feign da autonomia recebeu primeiro Spring 404 porque uma instância remota antiga de manutenção ainda estava registrada no Nacos; a chamada chegou ao 9605 local depois do deregistro.

## Empty Apply List Root Cause
- On 2026-12-08 the filter constants were confirmed: FlowableConstants.BizState.FINISHED = "2" (FlowableConstants.java:79 and :116); DataConstants.TheState.VALID = "0" (zhi2-maintenance-server DataConstants.java:23).
- A 2026-12-08 database audit found zero UNLINKED applies with biz_state=2/the_state=0: every UNLINKED apply is biz=0/the=1 (deleted), and every biz=2/the=0 apply is LINKED, so no row satisfies maintenance_project_code IS NULL plus bizState=2 plus theState=0.
- Therefore maintenanceApplyService.listProjectApply returns [] for any projectId; the "select application" branch reached from budget/final-account announcement deep links is structurally unreachable, not a project-64162-only issue.
- Related frontend finding in 园区V2H5: GET /maintenance/fundusage/owner/selectMaintenanceApplyDetail expects applyNo = maintenanceApplyNo (e.g. WXSQ20260813000001), not the numeric DB id; using numeric id 74843 returned HTTP 400 code 6005 "维修项目不存在". api.js mapApplyRow sets id = row.maintenanceApplyNo; stages are G=estimate, Y=budget (businessType 0), J=final account (businessType 1).

<!-- MEMORY_FIELDS
{
  "category": "service",
  "name": "zhi2_maintenance",
  "source_extraction_id": "433675ed04e944adaefb4cfb2bf20f92",
  "version": 5,
  "memory_type": "entities"
}
-->