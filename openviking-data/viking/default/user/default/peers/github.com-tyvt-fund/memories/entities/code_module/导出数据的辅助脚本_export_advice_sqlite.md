# export advice sqlite.py（实体记录）
export_advice_sqlite.py 是 fund 仓库中用于导出 advice payload 数据的辅助脚本。

## Payload
- `_build_payload()` 位于 `export_advice_sqlite.py:135-171`，生成包含 `baseClose`、`recompute` 和 `config` 的 by_code 加 config 的 payload。
- inline-data 计划的 `build_inline_payload()` 旨在复用 `_build_payload()`，并使用内存中的 backtest 分段。

## 输出
- 预期的 inline payload 是 `{generated_at, schema_version, basis, config}`。
- 它不应读取 SQLite 或旧的导出产物。
- 它不应是 `backtest_html.py` 的直接结果；实现前必须通过 grep 验证 sections 来源和 advice-block 插入点。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "export_advice_sqlite",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "export_advice_sqlite",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->