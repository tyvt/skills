# Tencent 行情时间戳格式
Tencent 实时行情 API 会根据市场以两种格式返回指数时间戳。

## 按市场划分的格式
- A 股指数（cs930955, csH30269, sh000688, sh000922, sz399006）将 `fields[30]` 返回为 14 位紧凑字符串，例如 `20261207140453`。
- 美股指数（usINX, usNDX）将 `fields[30]` 返回为 19 字符的可读字符串，例如 `2026-12-04 16:45:25`。

## 回测实现
- `backtest_html.py` 第 1034-1037 行使用 regex 将 14 位形式转换为 `YYYY-MM-DD HH:MM:SS`，并保持可读形式不变。
- 该转换逻辑由 ty 在 2026-12-04 的提交 `2072715` 中引入（`feat(backtest): 5s live refresh during trading hours only`）。
- advice card 的 live 行以 `YYYY-MM-DD HH:MM:SS` 格式渲染时间戳，例如 `2026-12-04 17:15:59`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "quote_api",
  "name": "tencent_quote_timestamp",
  "source_extraction_id": "7dfd526c42e444a3af44e89fd4c9bde5",
  "version": 1,
  "memory_type": "entities"
}
-->