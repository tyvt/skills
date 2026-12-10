# zhi2 autonomy（实体记录）
Backend Java do módulo de autonomia imobiliária que consulta decisões, participantes e respostas de votação.

## Estrutura
- Repositório em `D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server`.
- `DecisionPlayer` contém `Long decisionRangeId`, `String idNumber`, `List<Long> decisionRangeIdList`, getters/setters para esses campos e `toString` com `decisionRangeId` e `idNumber`.
- `HouseIdNumPlayerVo` contém `String pjIdNumber`.
- `DecisionResponse` contém `List<Long> decisionRangeIds`.

## Consultas de participante e intervalo
- `DecisionPlayerService.listByIdNumberAndDecisionId(String idNumber, Long decisionId)` está declarado na interface e implementado em `DecisionPlayerServiceImpl.java:52-58`.
- A implementação cria `DecisionPlayer`, define `idNumber`, estado `VALID` e `decisionId`, e chama `decisionPlayerMapper.selectTMfDecisionPlayerList`.
- `APPDecisionServiceImpl.java:1030` e `:1170`, além de `DecisionResponseServiceImpl.java:221`, chamam `listByIdNumberAndDecisionId`.
- `APPDecisionController.java:186-188` expõe `GET /listDecisionRangeId(decisionId)` e retorna `appDecisionService.listDecisionRangeId(decisionId)`; também existe `/manage/listDecisionRangeId(manageId)`.
- `APPDecisionServiceImpl.listDecisionRangeId` carrega a decisão, lança `表决不存在！` se ausente, obtém `SecurityUtils.getCtUserLoginInfo()`, lança `请先登录！` se não houver login e exige `UserRealNameStatus.AUDITED`, senão lança `请先实名认证！`.

## Branch huishan
- No branch `develop/v2.6.2-huishan`, `getMaintainResult → selectOptionH5/V2` consulta por `decisionId` sem intervalo do frontend.
- Nesse fluxo, o filtro de `decisionPlayerIdNumber` está comentado em 35316 e, quando `decisionRangeId` fica vazio, `DecisionResponseMapper.xml:140-145` filtra apenas por `decision_id`.
- `selectRecordH5(DecisionView decisionView)` obtém `decisionView.getDecisionRangeId()`, aplica esse valor em `DecisionResponse` e usa `selectTMfDecisionRecordList`.
- `fillMyDecisionInfo` escolhe a resposta mais recente por `createTime`, busca opções com `selectTMfOptionDecisionList` e preenche `AppMyDecisionInfoVO` com conteúdo, nome do participante, assinatura e hora.
- Se não há opções consultadas, `fillMyDecisionInfo` usa `latest.getDecisionOptionName()`; se não encontra `DecisionResponse`, usa `latest.getDecisionPlayerName()` e `latest.getCreateTime()`.

## Capacidade de filtro
- Como `DecisionPlayer` guarda `idNumber` e `decisionRangeId`, o backend consegue inferir os intervalos do usuário autenticado a partir de `idNumber + decisionId`, sem exigir `rangeId` do frontend.
- Existe `DecisionRangeController`/`DecisionRangeService.listDecisionRangeIds`, e `APPDecisionService.listDecisionRangeIdByManageId` retorna `Map<Long, List<Long>>` para gestão.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "projeto de software",
  "name": "zhi2_autonomy",
  "source_extraction_id": "5c702e3f77ea4d288df027dc748d851e",
  "version": 1,
  "memory_type": "entities"
}
-->