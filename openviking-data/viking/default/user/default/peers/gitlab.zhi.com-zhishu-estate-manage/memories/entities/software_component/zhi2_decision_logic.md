# 摘要
# Zhi2 Decision Logic
Decision-range self-check logic in the `APPDecisionServiceImpl` class of the zhi2-autonomy module.

## Location And Core Rule
- Located at `APPDecisionServiceImpl.java` in `com.zhishu.autonomy.app.service.impl`.
- `getMaintainResult` sets `decisionRangeIds` only from `selfDecisionRangeIds(decisionId)` and ignores frontend parameters.
- `selfDecisionRangeIds` trusts the login user's ID number from `SecurityUtils.getCtUserLoginInfo()` as the key.
- The design deliberately does not trust frontend-provided `idNumber` or `rangeId` values.

## Self-Check Matching
- `selfDecisionRangeIds(Long decisionId)` builds `idNumberCandidates` from the raw ID number plus its SM4 uppercase ciphertext (`encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase()`) when different, because the database may store plaintext or SM4 ciphertext due to `encryption.enabled`.
- It queries `t_decision_player` with `decisionPlayerService.listByIdNumberAndDecisionId(candidate, decisionId)` for each candidate and collects non-null `decisionRangeId`.
- When no player ranges are found, it falls back to `t_decision_response` filtered by `theState=VALID`, `decisionId`, and `decisionPlayerIdNumber in idNumberCandidates`, collecting non-null `decisionRangeId` distinctly.
- Not logged in, blank ID number, empty fallback result, or any exception all yield an empty range list (fail-closed).

## Related Range Lookup Methods
- `getDecisionRangeId(Long decisionId, String idNumber)` returns the first matching decision player's `decisionRangeId`, or null when none is found.
- `listDecisionRangeId(Long decisionId)` validates the decision exists, the user is logged in, and real-name status is `AUDITED`; it then calls `remoteHouseObligeeService.queryByCertNumber` with the login user's `certNumber` and `realName`, collects `houseId`s, and returns ranges whose `houseId` is in that set.
- `listDecisionRangeIdByManageId(Long manageId)` validates login, `AUDITED` real-name status, that the decision manager exists, and that the decision list is non-empty.

## Related Tables
- `T_DECISION_PLAYER` and `T_DECISION_RESPONSE` store decision participation and vote records in the development database.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "software_component",
  "name": "zhi2_decision_logic",
  "source_extraction_id": "afc8160e7b0e40aea72e912977b0ac1b",
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "version": 3,
  "memory_type": "entities"
}
-->