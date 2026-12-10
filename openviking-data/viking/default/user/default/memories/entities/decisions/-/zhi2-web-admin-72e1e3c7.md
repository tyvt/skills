---
decision_id: -/zhi2-web-admin-72e1e3c7
source_repo: 门户/zhi2-web-admin
commit_sha: 72e1e3c76919fa7456033b7bf0ef3e171b3667c8
created: 2026-11-09
dedup_key: afd6d0a48f239354
---

# fix(market-monitor): 交易面板年份/月份选项上限为当前年月



- 年份改为按当前年动态生成，最多当前年，不再出现将来年份
- 月份在当前年仅到当前月，历史年放开到 12 月
- 增加 year 联动钳制与初始化校正，避免跨年/切换年份落到将来日期

禅道: 无


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->