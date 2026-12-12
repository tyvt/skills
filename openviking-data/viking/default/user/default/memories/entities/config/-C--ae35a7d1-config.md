---
decision_id: -C--ae35a7d1-config
source_repo: 苏住房防汛C端
commit_sha: ae35a7d1d36b0f3d665c614850ba362840e8df29
created: 2026-11-06
dedup_key: config:efcde7710182a861
memory_type: config
---

# feat(project-check): add 物业自查 demo mock data covering all UI surfaces



- 新增 src/mock/evaluationSeed.ts：物业自查完整演示数据集（统计/待办任务/已完成记录/可选区域/检查信息/填写表单/检查详情/整改详情全链路）
- evaluation store 读接口在 VITE_EVALUATION_MOCK=true 时返回本地 mock，其余模式（remote/demo）行为不变
- dataMode 新增 isEvaluationMockEnabled()
- .env.test 开启 VITE_EVALUATION_MOCK；.env.example 增补开关说明

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->