# Summary
On 2026-12-07, the assistant started updating the documentation line and the shown `DATA_SOURCES.md:179` still listed `https://cdn.jsdelivr.net/npm/echarts@5/dist/echarts.min.js` for ECharts 5.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Now update the docs line and verify with static checks.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\DATA_SOURCES.md (Lines 175-182 of 204) ===
[Notice: revision=73fa657f712e8de19b5832ebffbce3ddb3eba8bec65093ceb2a7c793bb7d9415; bytes=9741.]
175 | ## 九、前端 CDN（回测 HTML 图表）
176 |
177 | | 资源 | 地址 | 用途 |
178 | |------|------|------|
179 | | ECharts 5 | `https://cdn.jsdelivr.net/npm/echarts@5/dist/echarts.min.js` | `backtest_html.py`、`backtest_report....

<!-- MEMORY_FIELDS
{
  "event_name": "cdn_doc_review",
  "goal": "Inspect CDN documentation",
  "summary": "On 2026-12-07, the assistant started updating the documentation line and the shown `DATA_SOURCES.md:179` still listed `https://cdn.jsdelivr.net/npm/echarts@5/dist/echarts.min.js` for ECharts 5.",
  "ranges": "113-117",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "events"
}
-->