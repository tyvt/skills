---
decision_id: -/zhi2-web-admin-8c5bfa8e
source_repo: 门户/zhi2-web-admin
commit_sha: 8c5bfa8e260aa2602d040f6a4f6c76b147c7bf70
created: 2026-11-09
dedup_key: 02e8c6c2ed8f9a5f
---

# fix(marketMonitor): 市场监测大屏改用系统字体并提升图表文字清晰度



- 移除 index.html 中 Google Fonts 外部字体包依赖（Noto Sans SC / JetBrains Mono / Plus Jakarta Sans）
- dashboard.css 字体变量改为系统默认字体栈；清理 .font-mono 残留的 JetBrains Mono
- 6 个图表面板的标签/图例/坐标轴文字加深(#334155)、加大字号、加粗(fontWeight:600)，
  canvas 数字标签改系统等宽栈，动态数据色兜底(|| '#64748b')保留


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->