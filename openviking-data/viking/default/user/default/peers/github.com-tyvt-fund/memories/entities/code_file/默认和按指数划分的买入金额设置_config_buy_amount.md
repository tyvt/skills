# config/buy amount.py（实体记录）
config/buy_amount.py 为基金仓库定义默认和按指数划分的买入金额设置。

## 默认值
- `BUY_AMOUNT_DEFAULT` 通过 `_env_float("BUY_AMOUNT_DEFAULT", 50)` 设置。
- `BUY_AMOUNT_BASE_BY_CODE` 使用 `_env_float` 以及针对 NDX、SPX、399006、000688、H30269、000922 和 930955 的按代码环境变量。
- 配置的环境变量是 `NDX_BUY_AMOUNT`、`SPX_BUY_AMOUNT`、`399006_BUY_AMOUNT`、`000688_BUY_AMOUNT`、`H30269_BUY_AMOUNT`、`000922_BUY_AMOUNT` 和 `930955_BUY_AMOUNT`。
- 当环境变量未设置时，每个按代码设置都会回退到 `BUY_AMOUNT_DEFAULT`。

## 查找
- 一处查找使用 `BUY_AMOUNT_BASE_BY_CODE.get(index_code, BUY_AMOUNT_DEFAULT)`。
- 另一处查找使用 `BUY_AMOUNT_BASE_BY_CODE.get(code, BUY_AMOUNT_DEFAULT)`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "config_buy_amount",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "config_buy_amount",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->