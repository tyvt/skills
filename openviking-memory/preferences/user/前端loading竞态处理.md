---
audit_status: valid
last_checked: 2026-11-28T14:07:20+08:00
verdict_note: 工作流偏好记忆(双接口loading加requestSeq防竞态)，requestSeq在多仓请求拦截器命中，无反证
---
- 习惯在双接口（列表主键+详情）均未完成时保持根节点 v-loading="loading"，用 try/finally 与 requestSeq 确保仅最后一次请求全部完成才关闭 loading，防止竞态。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "前端loading竞态处理",
  "source_extraction_id": "f9ec5b11ea454e45917b012e0977c33f",
  "version": 1,
  "memory_type": "preferences"
}
-->