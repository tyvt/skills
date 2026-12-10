# rrule 未来实例校验（实体记录）
对包含 rrule 的重复规则或日程校验时，规则必须至少产生一个严格位于未来的实例，否则校验失败。

## 规则
- 校验失败时返回错误码 `not_future`，消息为 `rrule must contain an occurrence strictly in the future.`

## 应用记录
- 2026-12-10 18:32（Asia/Shanghai），会话中出现 `DTSTART;TZID=Asia/Shanghai:20261210T183225`，随后校验返回 `not_future` 错误，提示 rrule 必须包含严格位于未来的实例。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "rrule_future_check",
  "source_extraction_id": "b582f74d1f30434481c58695bb32b831",
  "version": 1,
  "memory_type": "entities"
}
-->