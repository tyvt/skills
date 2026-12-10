---
decision_id: -/zhi2-web-admin-77a7e6de
source_repo: 门户/zhi2-web-admin
commit_sha: 77a7e6deea2b857bf50e4d40fdcd57dddc8a4463
created: 2026-11-09
dedup_key: 9c5736dc7ac4723f
---

# fix(portal): 租赁企业详情弹窗经营范围长文本在固定宽度内换行



- 企业详情弹窗改为固定 880px 宽度，避免长经营范围把 fit-content 弹窗撑到满屏
- 独占整行字段（经营范围）值允许换行，超出按任意处断行


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->