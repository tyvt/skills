---
decision_id: -V3/zhi2-web-admin-b5bcd6b1
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b5bcd6b1efe05436cae9c1514b8eb6837682f0b3
created: 2026-11-03
dedup_key: 30ff45dd8b7b2730
---

# fix(价格备案参数): 起始时间改为单个日期选择器(bug 6086)

决策背景：命中决策信号 改为。

- 起始时间由 datetime 改为 date，value-format 改为 yyyy-MM-dd
- detailCallback 回填时截断为 yyyy-MM-dd 以匹配日期选择器
- beforeSaveHook 提交时补齐 00:00:00 保持后端 datetime 契约

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->