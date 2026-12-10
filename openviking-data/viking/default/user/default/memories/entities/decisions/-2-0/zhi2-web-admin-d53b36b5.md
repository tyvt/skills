---
decision_id: -2-0/zhi2-web-admin-d53b36b5
source_repo: 产品2.0/zhi2-web-admin
commit_sha: d53b36b5596c5df725fca757793dc66d7649f7fe
created: 2026-02-11
dedup_key: 1e8364178490b17b
---

# fix(planRecruitDecision): 修正发布链接对话框中的ID引用问题



将原使用detailData.id的地方改为使用组件内部的id变量，确保链接生成和跳转时使用正确的ID值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->