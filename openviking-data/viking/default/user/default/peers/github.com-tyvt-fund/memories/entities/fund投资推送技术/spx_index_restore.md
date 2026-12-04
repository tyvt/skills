# 标普500(SPX)指数与买点恢复
fund 投资推送仓库从 git 历史选择性恢复了标普500指数、买点、数据拉取与每日脚本覆盖。

## 架构与买点逻辑
- 买点算法在 `us_index_signal.py` 中为泛型 `_cfg(key, suffix)`，恢复 `SPX_*` 阈值即恢复买点逻辑，无需改算法
- `config/indices.py` 设 `SPX_INDEX`、`US_INDEX_KEYS=("ndx","spx")`，按 key 自动驱动配置、数据、信号、报告、回测覆盖
- SPX 数据源用 `.INX`/`SP500` 与 spx 缓存；SPY 股息率用 SSGA 回退，依赖顶层 `import re`

## 恢复来源与提交
- 依据移除提交 `cc1b89c`/`afe9e96` 的 SPX hunk 选择性恢复，未恢复 ZZ1000/000852 等其他变更
- 提交 `2f7738c`，25 文件 +230/-28，用户确认「实施 + 仅提交」，仅本地提交未推送
- 恢复中补回随 SPX 一起被删的顶层 `import re`（SSGA 股息回退依赖）

## 验证与待办
- 25 文件 `py_compile` 全过；`is_buy("spx")`/`evaluate_signal`/增速回退冒烟通过；无 ZZ1000/000852 回归
- 数据拉取：SPX 价格 3503 行、日频面板 3503 行、股息率 0.0103；`--check-local` 报缓存完整
- `daily_sync_and_regen.py --dry-run` 打印 `NDX,SPX` 并正常退出；待办：如需推送远端需用户确认

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "fund投资推送技术",
  "name": "spx_index_restore",
  "source_extraction_id": "34d033796c764923b5bc937af520100e",
  "version": 1,
  "memory_type": "entities"
}
-->