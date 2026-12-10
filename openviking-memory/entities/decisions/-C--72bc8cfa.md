---
decision_id: -C--72bc8cfa
source_repo: 苏住房防汛C端
commit_sha: 72bc8cfa4e1867f37f2ee80f6e0615be0694c4fb
created: 2026-11-11
dedup_key: 143a84cc05756536
---

# fix(portal): 待办数量统一取任务中心列表总数，修复首页角标与列表条数不一致(bug 6457)



- 首页/我的待办角标原读取 getTaskCount().todoNum（与任务中心列表口径不同，出现「首页12/列表3」），现统一取 getTodoTaskList 真实总数，保证首页角标=进入后列表条数
- 移除「我的」页任务中心「待处理」文案角标，改为展示真实待办数量

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->