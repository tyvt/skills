# 摘要
On 2026-12-10, for ZenTao 3239, the user-selected resolution changed the market-monitor trend baseline to `tests/e2e/fixtures/market-monitor/trend-reference-1920.png`, added `REF_DY=2` vertical alignment, changed pixelmatch tolerance from 0.1 to 0.2 to absorb ECharts antialiasing, and kept the 98% similarity threshold.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Updated todo list: 0 pending, 0 in progress, 6 completed.
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: **禅道3239 链路终止——第4节未完成项全部清空，目标达成，不排下一跳。**

**裁决执行**（用户选"改基准为同条件参考渲染图"）：新增基准 `tests/e2e/fixtures/market-monitor/trend-reference-1920.png`（参考 HTML 1920×1080 同视口渲染）；spec 基准改指该文件、加 REF_DY=2 垂直对齐、pixelmatch 容忍度 0.1→0.2 吸收 ECharts 版本抗锯齿，相似度门槛仍 98%。

**证据**：E2E 2 passed，相似度 **98.22%**（28289/1587600）≥98%；...


<!-- MEMORY_FIELDS
{
  "event_name": "trend_baseline_adjusted",
  "goal": "adjust trend baseline",
  "summary": "On 2026-12-10, for ZenTao 3239, the user-selected resolution changed the market-monitor trend baseline to `tests/e2e/fixtures/market-monitor/trend-reference-1920.png`, added `REF_DY=2` vertical alignment, changed pixelmatch tolerance from 0.1 to 0.2 to absorb ECharts antialiasing, and kept the 98% similarity threshold.",
  "ranges": "22-24",
  "source_extraction_id": "d44e8ca4517e4d0db2ea04c35122203e",
  "version": 1,
  "memory_type": "events"
}
-->