# fund repository（记录）
`fund` repository 是位于 `D:\repository\fund` 的 DSH Web workspace，其中包含 backtest HTML 报告。

## 结构
- Backtest 报告存储在 `output/backtest/` 下，包括 `trade_inception_present.html`。
- backtest HTML 文件是独立的静态 HTML，带有 inline JavaScript 且没有 `package.json`，因此不适用 npm build。

## 关键报告细节
- `trade_inception_present.html` 使用 inline helpers，例如 `formatPct`、`fwdReturn` 和 `H6`。
- 其 return-metric 字段包括 `marginalReturn6m`、`marginalReturn12m` 和 `marginalValidCount`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "repository",
  "name": "fund_repository",
  "source_extraction_id": "138a1e8b4dfa4ad3b68ef3aec427703e",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "repository",
  "name": "fund_repository",
  "source_extraction_id": "138a1e8b4dfa4ad3b68ef3aec427703e",
  "version": 1,
  "memory_type": "entities"
}
-->