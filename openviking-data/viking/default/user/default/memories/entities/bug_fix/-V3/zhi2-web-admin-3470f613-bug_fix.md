---
decision_id: -V3/zhi2-web-admin-3470f613-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3470f613c4aa68693e0fb4176aca82e2c66d660e
created: 2026-11-05
dedup_key: bug_fix:7199c54b845f5c01
memory_type: bug_fix
source_issue: 6207
---

# fix(presale-permit): 修复审批流程抽屉底部被裁切导致流程信息无法滚动 (bug 6207)



.attachment .el-drawer 仅将抽屉 top 下移导航栏高度(88px)，但保留 Element 默认
height:100%，导致抽屉底部超出固定定位且 overflow:hidden 的 .el-drawer__wrapper，
底部 88px 被裁掉，审批流程/流程信息 时间线无法滚动到最后。

补充 height: calc(100% - var(--navbar-height, 88px)) 与 top 偏移对应。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->