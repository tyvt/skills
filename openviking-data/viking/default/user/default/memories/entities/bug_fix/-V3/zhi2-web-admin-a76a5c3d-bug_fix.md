---
decision_id: -V3/zhi2-web-admin-a76a5c3d-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: a76a5c3d449ea82783c07f6f0cc91ab1b0704eec
created: 2026-11-05
dedup_key: bug_fix:73536ccb1ac074eb
memory_type: bug_fix
source_issue: 6237
---

# fix(bug6237): 交付备案选楼弹窗改用公共选择弹窗组件消除右侧与底部留白



- DeliverySelectBuildingDialog 改用 zs-select-dialog(building-table-mode)：
  auto-height + el-table 原生 fit 撑满宽度、紧凑内边距，消除表格右侧与末行下方留白
- 保留 confirm emit 契约与 dialogTestId/confirmTestId，DeliveryScopeSection 无需改动
- 对齐 PresaleSelectBuildingDialog/CashsaleSelectBuildingDialog 公共写法

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->