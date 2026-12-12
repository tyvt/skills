---
decision_id: -C--25ec2ddd-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 25ec2ddd0a82e30f1c2c7e3924e340af06678ee2
created: 2026-12-08
dedup_key: bug_fix:46e73a6cb442276b
memory_type: bug_fix
source_issue: 7333,7334
---

# fix(bug7333/bug7334): 汛中巡检表头字段展示 + 救援详情现场照片回填



bug7334: rescueRowToRecord 回填 values.photos，修复求援工单详情现场照片 0/6；bug7333: 汛中抢险处置/险情处置结果字段展示，save 与详情共用 HEADER_KEYS；补 bug7334 单测。实机验证现场照片 1/6。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->