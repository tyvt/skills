# daily sync and regen.py（实体记录）
daily_sync_and_regen.py 是 fund repository 的每日同步与重新生成脚本。

## Advice 导出
- 在 `daily_sync_and_regen.py:115-125` 处，它调用了旧的 `export_advice_sqlite.py` 导出，失败时只会产生警告。
- inline-data 计划要求删除该旧导出调用。

## 清理
- 如果复用 `export_advice_sqlite.py`，则必须移除其中的 DB write、wasm copy 和 engine copy 步骤。
- 如果不复用它，则应删除 `export_advice_sqlite.py`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "daily_sync_regen",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "daily_sync_regen",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->