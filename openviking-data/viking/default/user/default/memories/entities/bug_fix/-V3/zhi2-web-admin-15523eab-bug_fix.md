---
decision_id: -V3/zhi2-web-admin-15523eab-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 15523eab0819d19e7c3d9063dec996d8079662c4
created: 2026-10-29
dedup_key: bug_fix:a9da1ca522b2f671
memory_type: bug_fix
---

# fix(detail): 详情页内滚容器滚动条槽位恒定，修复部分分辨率下表单抖动



内容高度贴近容器高度时滚动条反复出现/消失，宽度 ±15px 摆动叠加
label-width:auto 重新量测形成抖动闭环。给 .detail-from-container 及
detail-container 三类整页内滚形态统一加 scrollbar-gutter:stable。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->