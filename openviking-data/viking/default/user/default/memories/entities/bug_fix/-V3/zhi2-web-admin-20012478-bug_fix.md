---
decision_id: -V3/zhi2-web-admin-20012478-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 2001247828766ff771bc6eb561adafcbb9ebbc9c
created: 2026-11-09
dedup_key: bug_fix:6c0019d3349f1994
memory_type: bug_fix
---

# fix(company): 变更审核中企业基本信息附件按变更维度码 qybgxq 查询（禅道6363）



变更提交进入审核中后 displayAppendixBusId 已切到变更维度 changeId，但 displayAppendixBusCode 仍用备案码 040100，导致 040100+changeId 查不到变更维度快照附件。新增 displayAppendixAtChangeDimension，审核中时成对切到 DEVELOPER_CHANGE_APPENDIX_BUS_CODE(qybgxq) 与 changeId 配对。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->