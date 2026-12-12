---
decision_id: -H5-053a54d7-bug_fix
source_repo: 无锡锡山业主决策H5
commit_sha: 053a54d7ed30520f03312c7a131accfc5a84429e
created: 2026-02-08
dedup_key: bug_fix:e19b8fcc3922ae14
memory_type: bug_fix
---

# fix(api): 修复URL拼接时未处理相对路径的问题



当URL不以http开头时，自动添加当前窗口的origin作为前缀，确保请求能够正确发送

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->