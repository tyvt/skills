---
decision_id: -G/zhi2-web-admin-f6a9c126
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f6a9c12655316f3e0ffe97be47ac92a0fa2a24a6
created: 2026-10-26
dedup_key: 572c2a5c24b238a8
---

# fix: B端首页物业管理标准化评价改为静态展示

决策背景：命中决策信号 改为。

GET /evaluation/portal/getBEvaluationData 后端未实现(404)，
删除该接口调用，改为本地静态数据 B_EVALUATION_STATIC，
接口就绪后再接入。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->