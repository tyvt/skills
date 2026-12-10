---
decision_id: -V3/zhi2-web-admin-e9c08737
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e9c08737fdd73106d17c2794afcd5f414f8dfe3b
created: 2026-11-09
dedup_key: a1d303b863c4dc5d
---

# fix(bug-6380): 开发企业股东信息新增股东持股比例保留2位小数



持股比例输入框由 zs-input 改为 amount-input(unit=%)，失焦按2位小数四舍五入；
保存 getForm 时统一 formatFixedDecimal 保留2位小数，避免提交未格式化原始值。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->