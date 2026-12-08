# tyvt-fund 项目
位于 D:\repository\fund 的代码仓库，主分支 master，涉及建议数据的导出与前端实时重算。

## 关键模块
- `export_advice_sqlite.py`：导出建议数据；`_recompute_meta` 从 snapshot 的 `low_lookback_days` 取回看天数（默认 90），`build_inline_payload` 从内存 sections 构建内联 payload，不读 SQLite。
- `web/advice_engine.js`：前端建议引擎，含实时价格重算、`changeMultiplier` 加码倍数、信号翻转逻辑及 `changePct` 返回。
- `live_snapshot.py`：构建实时快照，写入 `live_close`、`live_price_delta_pct` 及回撤、均线、区间位置相关字段。

## 计划约定
- 计划文件存放于 D:\plan，模板为 D:\plan\TEMPLATE.md，包含前因后果、已核验事实、实施方案、风险回滚、验证计划、范围六节。
- 编码/样式改动必须先出计划并用 todo_write 列出步骤，再落盘（orchestrator-gate 全项目强制）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "tyvt_fund",
  "source_extraction_id": "b695282ef82648789929b65fb907bf23",
  "version": 1,
  "memory_type": "entities"
}
-->