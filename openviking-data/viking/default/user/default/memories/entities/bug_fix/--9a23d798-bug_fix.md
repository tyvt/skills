---
decision_id: --9a23d798-bug_fix
source_repo: 昆山市民
commit_sha: 9a23d7982c3fa0d8fad9e4751ed103589aa49ba0
created: 2026-12-01
dedup_key: bug_fix:2ca599231bc39348
memory_type: bug_fix
---

# fix(contract): 回退桥接绝对地址改动，恢复相对路径传给宿主 downloadFile



e009e74 传相对 url 时电脑端下载正常；0d3ceba 拼 absoluteUrl 后各端均失败，
宿主 downloadFile action 按相对路径自行拼域名，拼绝对地址导致地址非法。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->