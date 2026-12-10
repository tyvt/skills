---
decision_id: -V3/zhi2-web-admin-7ea6073b
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 7ea6073b177ec58eb62cca08e7b37ee771207d50
created: 2026-11-10
dedup_key: 4b0a1cd895a98b29
---

# fix(presale): 合同换房列表业务状态改用 dictUrl 渲染字典中文



业务状态列原为 options: bizStateOptions，异步字典未回填导致显示原始码值 '2'。
改为 dictUrl: 'BIZ_STATE'，与预售模块 contractRevoke/versionManagement/contractMainInfo 一致，回显字典中文。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->