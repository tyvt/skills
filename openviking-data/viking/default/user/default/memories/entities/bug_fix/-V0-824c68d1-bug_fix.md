---
decision_id: -V0-824c68d1-bug_fix
source_repo: 园区V0
commit_sha: 824c68d1bf002277897c96b9ec7410c40fec0a7f
created: 2026-03-13
dedup_key: bug_fix:eb64c5d78d93a131
memory_type: bug_fix
---

# fix(acc): 分离开户楼幢表和业主户开户明细表的加载状态



将原本共用的loading状态拆分为loadingTable1和loadingTable2，分别控制开户楼幢表和业主户开户明细表的加载状态，避免两个表格加载状态互相干扰

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->