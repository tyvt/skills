---
decision_id: -C--1052ca65-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 1052ca659303cdbcd16d5b608da2dd9afcd4f07d
created: 2026-11-06
dedup_key: bug_fix:d250cb5358c34dd0
memory_type: bug_fix
---

# fix(防汛检查): 数量为 0 时减号按钮禁用



ref8443 各数量步进器的减号在值为 0 时未禁用。为所有减号按钮加
:disabled 与 disabled 类绑定（counters[i]<=0 时禁用），并新增
.counter-btn.disabled 置灰样式，避免 0 时仍可点减号。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->