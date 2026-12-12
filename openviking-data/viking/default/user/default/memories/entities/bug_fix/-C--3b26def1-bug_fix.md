---
decision_id: -C--3b26def1-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 3b26def1188eadde2e5b54b43ec7068ca4071d25
created: 2026-11-26
dedup_key: bug_fix:510bb1bb9e8881e0
memory_type: bug_fix
---

# fix: 安卓H5整改通知书走应用内预览页并修复返回跳首页



Android H5 点击查整改通知书改走 navigateTo 应用内 blob 预览页，返回保留 checkType 列表；iOS 仍走 previewFileWithAuth。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->