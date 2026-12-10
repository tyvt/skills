# 摘要
# APPDecisionServiceImpl
Classe Java do zhi2-autonomy que consulta opções, resultados e faixas de decisão para H5.

## Comportamento
- getMaintainResult(DecisionView) chama selectOptionH5V2 quando decisionWeightCalculateVersion é "v2"; caso contrário chama selectOptionH5.
- selectOptionH5 usa idNumber de decisionView ou, se vazio, SecurityUtils.getCtUserLoginInfo().getIdNumber().
- selectOptionH5 consulta DecisionPlayer por decisionId e decisionRangeId e marca registros próprios quando e.getIdNumber().equals(finalIdNumber).
- selectOptionH5V2 usa o idNumber do login e o criptografa com SM4 quando encryptionService.isEncryptionEnabled().
- selectOptionH5V2 compara finalCtUserIdNumber com decisionPlayerIdNumber usando StrUtil.equalsIgnoreCase.

## Exibição e assinatura
- selectOptionH5V2 ordena decisionOptionResponseMIES por createTime em ordem reversa e limita a subList(0, 1).
- A assinatura é carregada por selectTMfDecisionRecordByDecisionRecordId apenas quando o response ID está em myResponse.

## Faixas do usuário
- listDecisionRangeId valida existência da decisão, login e UserRealNameStatus.AUDITED antes de consultar rangeIds.
- listDecisionRangeId usa listMyHouseIds(ctUser) e selectRangeIdByDecisionIdsAndHouseIds para retornar faixas das casas do usuário.

## Âncoras em 2026-12-09
- Na revisão 2fd5980b274f7419528170444a951abb9d72be999749c6b0ab181ec505d036fa, APPDecisionServiceImpl.java tinha 1703 linhas.
- Métodos localizados: selectOptionH5 na linha 513, selectOptionH5V2 na 614, getMaintainResult na 1191, listDecisionRangeId na 1553 e listDecisionRangeIdByManageId na 1579.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "Código",
  "name": "appdecision_service_impl",
  "source_extraction_id": "6ac2abe0fcdd4327819d5741f2b20623",
  "version": 1,
  "memory_type": "entities"
}
-->