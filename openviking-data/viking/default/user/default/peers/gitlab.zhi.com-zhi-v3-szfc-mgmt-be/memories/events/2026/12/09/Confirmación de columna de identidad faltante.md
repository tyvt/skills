# Confirmación de columna de identidad faltante（记录）
El 2026-12-09, una consulta de solo lectura confirmó que la tabla T_LEASE_CONTRACT de la base Dameng dev «房地产监测V3» tiene 42 columnas y no incluye APPLICANT_TYPE/applicant_type; esto explica el error [无效的列名[APPLICANT_TYPE]] del log hop35 y los HTTP 500 en los endpoints 3.3/3.5/3.10 (selectById), descartando problemas de token o de lógica de código.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...| T_LEASE_CONTRACT | BDC_VERIFY_DATA | CLOB | 2147483647 | Y |
| T_LEASE_CONTRACT | BDC_VERIFY_TIME | TIMESTAMP | 8 | Y |
(42 rows, 297ms)
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: **P0 查库结论（只读，已确认）**：`房地产监测V3` 达梦库 `T_LEASE_CONTRACT` 共 42 列，**确无 `APPLICANT_TYPE` 列** —— 与 hop35 日志根因（`无效的列名[APPLICANT_TYPE]`）一致。3.3/3.5/3.10 的 500 确系 DB 缺列，非 token、非代码逻辑。

补列需确定精确类型/长度，我先在 worktree 窄范围查实体/Mapper 对 `applicant_type` 的映射定义。
...
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: **P0 事实已确认**：
- 实体 `LeaseContract.java:225` 与 DTO 中 `applicantType` 均为 `String`，注释「申请身份(1 出租人/2 承租人)」，`LeaseContractServiceImpl.java:251` 会 `setApplicantType` 落库。
- MyBatis 按驼峰→下划线映射为 `applicant_type`，但 dev 达梦库 `T_LEASE_CONTRACT` 42 列中**无此列**，故 3.3/3.5/3.10 的 `selectById` 全部 500。

补 DB 列属高风险/越权（改 dev 库 schema），按交接文档第 9 节第 2 步与 clarify-first，动手前须请你确认方向。

<!-- MEMORY_FIELDS
{
  "event_name": "Confirmación de columna de identidad faltante",
  "goal": "Confirmar causa raíz",
  "summary": "El 2026-12-09, una consulta de solo lectura confirmó que la tabla T_LEASE_CONTRACT de la base Dameng dev «房地产监测V3» tiene 42 columnas y no incluye APPLICANT_TYPE/applicant_type; esto explica el error [无效的列名[APPLICANT_TYPE]] del log hop35 y los HTTP 500 en los endpoints 3.3/3.5/3.10 (selectById), descartando problemas de token o de lógica de código.",
  "ranges": "21-22,50",
  "source_extraction_id": "f6b727e6b3184fc391c5c192e90690f8",
  "version": 1,
  "memory_type": "events"
}
-->