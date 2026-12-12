---
decision_id: -C/zhi2-mobile-shimin-f513ac04-bug_fix
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: f513ac04087eb22c5522e9a48c9a99df0f020de7
created: 2026-08-12
dedup_key: bug_fix:97c7b48637c31ba1
memory_type: bug_fix
---

# fix(fundPublicity): 修复资金公示的筛选和展示逻辑



1. 调整日志类型选项值为中文文本，新增转换函数适配后端参数
2. 修复筛选参数传递逻辑，当选择全部时不传递businessType
3. 修复列表查询时的贷款方向参数传递逻辑
4. 优化统计展示的空值处理，增加备选取值逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->