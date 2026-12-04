# 中证红利 000922 指数注册
投资推送红利模块于 2026-12-02 经链 fund-add-csi-dividend-000922 的 hop2 注册中证红利 000922（与 H30269 并存），全收益代码 H00922 映射已落地。

## 目标与流程
- 原始目标：在投资推送红利模块补充中证红利 000922，与 H30269 并存；接续交接文档第 9 节。
- 只读核验 000922/H00922 数据可拉性与 H30269 注册惯例；腾讯行情初返空，核对 realtime_quote 调用方式。
- 计划送审通过（74 分，无 P0）、用户确认后更新 frontmatter 并实施 P0+P1。

## 实现与验证
- 全收益代码 H00922 经 API 验证，000922 与 H00922 各 705 行 perf；确认 sh000922 可用，fetch_live_quotes 有实时价格。
- INDICES + DIVIDEND_TOTAL_RETURN_INDEX 已注册；index_meta 基日 20041231；dividend / buy_amount / ALL_BUY_INDEX_CODES 已配置；signal_param_catalog 000922 已登记。
- pytest tests/test_backtest_html.py 7 passed；000922 阈值首期复用 H30269 四项，已在 config/dividend.py 注释待回测微调。
- report.py --module dividend / push.py + 面板未执行（非 P0，需要时再做）。

## 提交与后续
- 提交 3ee6510：feat(dividend): register CSI Dividend index 000922 with H00922 TR mapping，仅 7 个生产文件，未纳入 .plan/.task-state。
- hop1 遗留的 c923a7a push 失败本会话未重试。
- 待用户决定：是否推送 3ee6510，或继续 dividend report/push + 交易面板实机验证。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "csi_dividend_000922_register",
  "source_extraction_id": "d178964ebbd349729146d4bff2322086",
  "version": 1,
  "memory_type": "entities"
}
-->