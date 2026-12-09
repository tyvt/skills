# Summary
On 2026-12-09, the empty decisionRangeIds for decisionId 2130548898501509120 were traced to a plaintext/ciphertext mismatch in the backend self-check. The dev database had 0 T_DECISION_PLAYER rows and 1 T_DECISION_RESPONSE row whose DECISION_PLAYER_ID_NUMBER was SM4 uppercase ciphertext (9AAD7F29...) and whose DECISION_RANGE_ID was 2130548907108220989; the plaintext login idNumber 320205199001010015 query missed it, so fail-closed returned an empty list.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...5 | approved_version: 1
6 | session: 本地启动zhi2-autonomy注册nacos-hop3
7 | ---
8 |
9 | # 计划：selfDecisionRangeIds 兼容明文/密文证件号
10 |
11 | ## 前因后果
12 | 上一链把后端自查改为"不信任前端传参、按登录人证件号自查决策范围"，但自查始终用明文证件号查库；登录态证件号是明文 `320205199001010015`，而 `t_decision_response` 存的是 SM4 大写密文，匹配不上 → fail-closed 返回空 `decisionRangeIds`。用户测 `decisionId=2130548898501509120` 仍空（"部署还是不对"），需兼容两种存储口径。
13 |
14 | ## 现状与证据（文件:行号/字段名）
15 | - `APPDecisionServiceImpl.java:1000-1028` `selfDecisionRangeIds`：`:1006-1007` 主路径 `listByIdNumberAndDecisionId(明文, decisionId)`；`:1013-1023` 回退路径 `LambdaQueryWrapper.eq(getDecisionPlayerIdNumber, 明文)`。
16 | - `DecisionPlayerServiceImpl.java:52-57`：主路径用明文 idNumber 组装实体查 mapper（XML 查询，非加密拦截器路径）。
17 | - `APPDecisionServiceImpl.java:539`：本类已有加密范式 `encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase()`；`encryptionService.isEncryptionEnabled()` 可判开关。
18 | - `OwnerCandidateApplyServiceImpl.java:516` 等 3 处已有兼容范式：`equals(明文) || equals(encrypt(明文))`。
19 | - `DataEncryptionServiceImpl.java:33-51`：`encrypt` 在 `encryption.enabled=false` 时原样返回；SM4 密文大写。
20 | - 实测：Redis 会话 `extensions.idNumber=320205199001010015`（明文）；自治 dev 库 `T_DECISION_PLAYER` 该 decisionId 0 行、`T_DECISION_RESPONSE` 1 行 `DECISION_PLAYER_ID_NUMBER=9AAD7F29...`（密文）、`DECISION_RANGE_ID=2130548907108220989`；本机 9606 直连返回 `decisionRangeIds:[]`。
21 |
22 | ## 实施方案...

<!-- MEMORY_FIELDS
{
  "event_name": "id_mismatch_diagnosis",
  "goal": "Diagnose empty range result",
  "summary": "On 2026-12-09, the empty decisionRangeIds for decisionId 2130548898501509120 were traced to a plaintext/ciphertext mismatch in the backend self-check. The dev database had 0 T_DECISION_PLAYER rows and 1 T_DECISION_RESPONSE row whose DECISION_PLAYER_ID_NUMBER was SM4 uppercase ciphertext (9AAD7F29...) and whose DECISION_RANGE_ID was 2130548907108220989; the plaintext login idNumber 320205199001010015 query missed it, so fail-closed returned an empty list.",
  "ranges": "117-127",
  "source_extraction_id": "802afe45eb1045288011d3caff1128cb",
  "version": 1,
  "memory_type": "events"
}
-->