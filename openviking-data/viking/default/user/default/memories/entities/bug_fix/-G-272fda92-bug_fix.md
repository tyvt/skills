---
decision_id: -G-272fda92-bug_fix
source_repo: 昆山G
commit_sha: 272fda92806724eb25b8de00b1bd961e71712120
created: 2026-02-02
dedup_key: bug_fix:e6cabf0cb841d6fa
memory_type: bug_fix
---

# fix(useFund): 在创建时初始化表格当不显示份额时



在AllocationTable和ShareTable组件中添加created钩子，当isShowShare为false时自动初始化表格，确保数据正确加载

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->