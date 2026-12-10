# Resposta de decisão（记录）


# Resposta de decisão
O componente decision-response do módulo zhi2-autonomy expõe e processa registros de decisão no backend estate-manage.

## Controlador
- `DecisionResponseController.java` fica em `D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionResponse\controller\DecisionResponseController.java`.
- `GET /app/{decisionResponseId}` (`getInfoForApp`) retorna `JsonResult<DecisionResponseVo>` usando `decisionResponseService.getInfoForApp(decisionResponseId)`.
- `POST` (`add`) cria uma decisão com `@Log(title = "决策记录", businessType = BusinessType.INSERT)` e retorna `JsonResult.success(decisionResponse.getDecisionResponseId())`.
- Em `add`, quando `decisionPlayerIdNumber` está em branco, o código obtém `UserLoginInfo` por `SecurityUtils.getUserLoginInfo()`, lê `extensions`, exige extensões não vazias e copia `UserExtensionName.ID_NUMBER` para `decisionResponse`; a validação adicional de `idNumber` vazio está comentada.
- `update` usa `@Log(title = "决策记录", businessType = BusinessType.UPDATE)` e `@PostMapping(headers = "zs-method=put")`, chama `decisionResponseService.update(decisionResponse)` e devolve `toAjax(...)`.

## Serviço e importação offline
- `DecisionResponseServiceImpl.java` fica em `D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionResponse\service\impl\DecisionResponseServiceImpl.java`.
- Na importação offline, cada resposta recebe `decisionId`, `decisionPlayerIdType` `"999"`, `decisionPlayerIdNumber`, `faceRecognition` `"1"`, `voteMethod` `DecisionConstant.ON_LINE`, `decisionRangeId`, `decisionTime`, `optionList`, é gravada por `add(decisionResponse)` e depois removida do iterator.
- A importação obtém `idNumber` de `next.getDecisionPlayerIdNumber()` com `orElse("").trim()` e rejeita `decisionResult` vazio com `ServiceException("决策结果为空")`.
- O option correspondente vem de `tMfOptionNameMap` por `decisionResult`, é adicionado a `optionList`, e a checagem `decisionOption == null && decisionOption.getDecisionOptionId() == null` precede `ServiceException("决策结果对应选项为空：" + decisionResult)`.
- `decisionRangeId` vem de `decisionRangeMap.get(position)` quando o mapa e a posição existem.

## Bloqueio
- `lockByDecisionId(Long decisionId)` chama `distributedLockService.lock(getOfflineRecordLockKey(decisionId), DECISION_OFFLINE_IMPORT_LOCK_EXPIRE)`.
- `unlockByDecisionId(Long decisionId)` chama `distributedLockService.unlock(getOfflineRecordLockKey(decisionId))`.
- `getOfflineRecordLockKey(Long decisionId)` retorna `OFFLINE_RECORD_LOCK + String.valueOf(decisionId)`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "componente_de_software",
  "name": "decision_response",
  "source_extraction_id": "7d65effb61d14d71bc582446df25307e",
  "version": 1,
  "memory_type": "entities"
}
-->