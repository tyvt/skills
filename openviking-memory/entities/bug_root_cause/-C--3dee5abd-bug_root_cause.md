---
decision_id: -C--3dee5abd-bug_root_cause
source_repo: 苏住房防汛C端
commit_sha: 3dee5abddbe6b3ec84b7c81bd88460d764cc0a47
created: 2026-11-12
dedup_key: bug_root_cause:142c2de7c8b1de02
memory_type: bug_root_cause
source_issue: 6457
changed_files: src/pages/home/index.vue,src/pages/mine/index.vue,src/utils/portalData.ts,tests/portal.test.ts
---

# fix(portal): remote 模式移除全部 mock/seed 回退，空待办展示真实空态(bug 6457)



- 根因：remote 模式任务中心接口返回空列表时 fetchList 回退 3 条 demo 假待办（seed-task-1/2/3），导致首页角标 0 与列表 3 条不一致
- portalData.ts：fetchList/fetchHome/fetchStudyTab/fetchMine/fetchDetail 的 seed 兜底全部限定 demo 模式；remote 空数据与接口异常均展示真实空态/0
- home/mine 页初始 ref 不再挂 SEED，remote 初始为空态（骨架屏）
- 新增 remote 空态单测；npm test 38/38 通过，uni build -m test 构建通过

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->