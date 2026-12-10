---
decision_id: -G/zhi2-web-admin-82826dcf
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 82826dcfd32650c6e99577db0d258411427157fd
created: 2026-11-24
dedup_key: b6a9f6c6710204ed
---

# feat(property): 平台数据录入明细表恢复非物业服务小区录入统计(2470)



撤销 3193942a6 对 2470 的 revert，恢复为按 8 类小区分类统计：
专业化物业管理住宅小区 / 专业化物业管理非住宅 / 街道社区托管 /
单位自管 / 业主自管 / 房管所管理 / 社会组织代管 / 无物业服务小区，
费率分母相应改为 residentComplexCount，表头允许换行。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->