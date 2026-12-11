# rrule 未来 occurrence 校验
这是 github.com-tyvt-skills 会话中出现的一条 rrule 校验约束。

## 约束
- rrule 必须包含严格位于未来的 occurrence，否则校验失败。
- 失败时返回错误码 not_future，消息为 "rrule must contain an occurrence strictly in the future."

## 记录
- 2026-12-10 会话中观察到该 not_future 校验错误。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "校验规则",
  "name": "rrule_future_occurrence",
  "source_extraction_id": "6abceece0692470f8af3959dd8359f50",
  "version": 1,
  "memory_type": "entities"
}
-->