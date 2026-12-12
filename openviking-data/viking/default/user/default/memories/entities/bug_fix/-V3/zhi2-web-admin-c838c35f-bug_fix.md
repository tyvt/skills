---
decision_id: -V3/zhi2-web-admin-c838c35f-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c838c35f2a7e20207879d4881945df1f2bbac4c4
created: 2026-11-09
dedup_key: bug_fix:0d6b925107db601f
memory_type: bug_fix
---

# fix(zs-table): content-scroll 容器横向滚动，修复奇安信旧内核下操作列被裁断(禅道#6358)



content-scroll 模式下 .el-table 被设为 width:max-content 整体变宽，
父级 .list-card{overflow:hidden} 直接裁掉变宽部分，导致右侧固定「操作」
列被窗口右缘截断且无滚动条。给 .zs-table-container--content-scroll
增加 overflow-x:auto，使变宽表格在容器内横向滚动、操作列可滚动到达。
现代浏览器内容可放下、该状态不激活，零影响。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->