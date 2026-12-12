---
decision_id: -G/zhi2-web-admin-9ef02974-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 9ef029745343190375f651ea7359b1f3b263d450
created: 2026-10-27
dedup_key: deploy_env:b4496085706fccbf
memory_type: deploy_env
source_issue: 5751
---

# bug 5751 【苏住房本地测试环境】首页-物业管理标准化评价，所有支持跳转的卡片均未支持跳转



- 覆盖小区数(①)按分组落检查计划：物业自查->社区检查计划、街道检查->街道检查计划
- 已核查小区数(②)落检查任务列表 checklist(evaluationType=02)
- 整改通知单周期改用 recordYear（列表无 startCreateMonth/endCreateMonth 字段）
- 发现问题数(③)去掉误加的 bizState=2，不再被过滤成已备案
- 评价卡片热区透传分组 key：stat-click(key, groupKey)
- B 端评价卡片静态假数据全部置 0
- E2E 增加 recordYear/禁用旧周期字段断言与 B 端全 0 用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->