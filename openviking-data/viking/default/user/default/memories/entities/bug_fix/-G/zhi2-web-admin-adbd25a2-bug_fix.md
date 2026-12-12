---
decision_id: -G/zhi2-web-admin-adbd25a2-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: adbd25a2fbdffb7db2bed00b09cdd98369618f25
created: 2026-11-03
dedup_key: bug_fix:e983e4cc4cd061dd
memory_type: bug_fix
---

# fix: 表决决策范围选择户室去掉楼盘表视图Tab并按楼幢汇总房屋列表(#2035)



- BuildingTableViewTabs 新增 showBuildingTableTab 属性，默认 true 不影响楼幢详情等页面
- 表决6个页面(option/multiply/general/repair/election/preparatory)传 false，仅显示列表视图
- 列表视图汇总所有楼幢(含已选幢)房屋，便于多幢核对，并保留跨楼幢勾选记忆
- 维修页列表补充单户勾选框与选中同步

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->