# OpenViking（实体记录）
OpenViking 是用于定时记忆审计的记忆存储和 CLI，用于写入和验证记忆记录。

## 行为
- `ov write --wait` 会按 URI 执行读取、写入和验证步骤，并且可能较慢，因为每次写入都会触发 embedding。
- 写入时，包含空格的 URI 文件名会被规范化为下划线，因此即使写入已发生，回读原始 URI 也可能返回 null。

## 审计用途
- 在 2026-11-28 的审计中，45 个 verdict 中有 43 个已应用，2 个包含空格的 URI 在回读验证失败后被跳过。
- 对于较慢的 apply 任务，可以通过审计日志的更新时间和最近条目检查进度。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "openviking",
  "source_extraction_id": "940f6afa2e9a41a98bae423635566751",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "openviking",
  "source_extraction_id": "940f6afa2e9a41a98bae423635566751",
  "version": 1,
  "memory_type": "entities"
}
-->