# OpenViking（实体记录）
OpenViking 是与用户当前记忆中文化任务相关的记忆存储系统。

## 技术机制
- 磁盘 live store 是真正生效源，API 主要承担 abstract 计算与重索引入口。
- 目录级 abstract 以 `.abstract.md` sidecar 文件存储，per-file abstract 字段实测为空。
- 全量枚举优先使用磁盘直扫，避免低效的 HTTP 树递归。

## 写回接口
- `/api/v1/content/write` 会向磁盘文件尾部追加一个 `MEMORY_FIELDS` 块，`/api/v1/content/read` 视图会剥离该块。
- 正确写回正文不应包含 `MEMORY_FIELDS` 块，并应使用 `wait=False` 后统一 reindex。
- 逐篇 `wait=True` 写回会触发同步重索引并可能超过 120 秒。

## 快照脚本
- `snapshot-openviking-data.mjs` 覆盖 `user/default` 整树（含 peers），输出到 `skills/openviking-data/`。
- `snapshot-openviking-memory.mjs` 只覆盖 own space。


<!-- MEMORY_FIELDS
{
  "category": "记忆系统",
  "name": "openviking",
  "source_extraction_id": "4787fd1fc25243369466cc5d938ffb25",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "记忆系统",
  "name": "openviking",
  "source_extraction_id": "4787fd1fc25243369466cc5d938ffb25",
  "version": 1,
  "memory_type": "entities"
}
-->