# Dual PE 清仓卖出
2026-12-07，fund 仓库实现了一个由开关控制的 dual-PE 清仓卖出功能；已验证一个新测试文件和四个修改文件，开关关闭状态下的基线回测已完成，但逐字段基线等价性仍待验证。

## 实现
- 新增测试文件 `D:\repository\fund\tests\test_dual_pe_clear_sell.py`，包含 10 个测试；该测试通过 monkeypatch whitelist 和 config lookup 来隔离 whitelist gate。
- 修改了四个文件：`cn_broad_signal.py`、`config/backtest_risk.py`、`cyb_signal.py` 和 `sell_trailing.py`；git 还显示该测试文件为 untracked。
- 一个功能开关控制新的卖出行为；关闭开关可复现变更前的基线行为。
- `get_cn_broad_signal_config` 只有指数 `000688` (STAR 50) 的配置，并且对未知代码会抛错，因此 whitelist gate 会限制有效代码。

## 验证
- 2026-12-07，10 个新测试通过，完整测试套件在 0.80s 内通过了 107 个测试（10 个新增加 97 个既有），exit code 为 0。
- 回测 CLI 支持 `--mode {trade,break-even,inception}`，默认值为 trade，并会重新生成 `trade_inception_present.md/html`。
- 开关关闭状态下的基线回测于 2026-12-07 作为后台任务 bash-661c7c7cbd584f09 完成，结果保存至 `output/backtest/trade_inception_present.md` 并刷新了 HTML panel；行情数据更新至 2026-12-04。

## 待办
- 通过检查输出文件并生成干净的 HEAD 基线，验证计划中的强断言：switch-off 输出与变更前的基线逐字段一致。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "dual_pe_sell",
  "source_extraction_id": "62db5f8905b846d580803975d94e0d2c",
  "version": 1,
  "memory_type": "entities"
}
-->