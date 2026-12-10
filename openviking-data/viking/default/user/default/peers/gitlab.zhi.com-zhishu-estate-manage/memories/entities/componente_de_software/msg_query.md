# 摘要
# Consulta de mensagens imobiliárias
O componente de consulta de mensagens do submódulo zhi2-property processa a paginação de avisos e anúncios.

## Arquivos e endpoint
- Controller: `D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\controller\MsgController.java`; service: `D:\repository\estate-manage\zhi2-property\zhi2-property-server\src\main\java\com\zhishu\property\msg\service\impl\MsgServiceImpl.java`; VO `SysMsgVo`: `D:\repository\estate-manage\common-framework\common-framework-api\src\main\java\com\zhishu\system\api\msg\domain\SysMsgVo.java`.
- `GET /v2.0/property/msg/page` retorna `PageResult<SysMsgVo>` e delega a `msgService.page(...)`; parâmetros: `pageNum`, `pageSize`, `code`, `displayLocation`, `msgType`, `keyWord`, `startTime`, `endTime`, `isEffective`, `msgBizType`, com a mesma assinatura em `MsgService.page`.

## Comportamento
- `MsgServiceImpl.page` verifica `SecurityUtils.isLogin()`; sem login, retorna `PageResult` vazio.
- Com `code` vazio, chama `remoteNoticeService.listLastest(pageNum, pageSize, displayLocation, msgType, deptIds, keyWord, startTime, endTime, msgBizType)`.
- Com `code`, resolve `deptId` por `displayLocation` entre complexo, comunidade ou subdistrito e chama `remoteNoticeService.list(pageNum, pageSize, displayLocation, msgType, keyWord, deptId, startTime, endTime, isEffective, msgBizType)`.
- `listComplexByUserId` busca identidades, casas, prédios e intervalos válidos/auditados de complexos; se faltarem casas, prédios ou complexos, registra aviso e retorna lista vazia para evitar HTTP 500.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "componente_de_software",
  "name": "msg_query",
  "source_extraction_id": "7d65effb61d14d71bc582446df25307e",
  "version": 1,
  "memory_type": "entities"
}
-->