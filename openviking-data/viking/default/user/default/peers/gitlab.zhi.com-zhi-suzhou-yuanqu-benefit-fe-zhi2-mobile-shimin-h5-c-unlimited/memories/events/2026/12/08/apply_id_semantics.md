# Summary
On 2026-12-08, the chain clarified that `api.js:206-208 mapApplyRow` sets `id` to `maintenanceApplyNo` such as `WXSQ...`, not the numeric database id; calling detail with numeric id 74843 returned `code:6005 维修申请不存在`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...23 | 4. **appId 语义澄清**：`api.js:206-208` `mapApplyRow` 把 `id` 设为 `maintenanceApplyNo`（`WXSQ...`），非数据库数值 id；直接拿数值 id（如 74843）调详情会 `code:6005 维修申请不存在`

[...]

链已改未提交（5 个 M）：`src/api/index.js:60/165-170`、`src/api/property....

<!-- MEMORY_FIELDS
{
  "event_name": "apply_id_semantics",
  "goal": "clarify apply id",
  "summary": "On 2026-12-08, the chain clarified that `api.js:206-208 mapApplyRow` sets `id` to `maintenanceApplyNo` such as `WXSQ...`, not the numeric database id; calling detail with numeric id 74843 returned `code:6005 维修申请不存在`.",
  "ranges": "23-24",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->