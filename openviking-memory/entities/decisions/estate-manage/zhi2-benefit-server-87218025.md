---
decision_id: estate-manage/zhi2-benefit-server-87218025
source_repo: estate-manage/zhi2-benefit-server
commit_sha: 872180255417b23e3ffbea9018445f46b0aa07ed
created: 2026-04-27
dedup_key: f5c19e863a288a04
---

# fix(pubMerchantNumber): 修复业务状态查询条件处理问题



- 修改查询逻辑以支持业务状态多值逗号分隔查询
- 将单一业务状态查询改为支持多个状态值同时查询
- 通过 split 方法解析逗号分隔的业务状态字符串为数组
- 保持原有 in 条件查询方式以支持多值匹配

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->