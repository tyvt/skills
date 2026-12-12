---
decision_id: -V3--64fa3d75-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 64fa3d75914ebb7fcfafae6c34041e2a9eaca1d1
created: 2026-11-09
dedup_key: bug_fix:a8d76e8dae3856ae
memory_type: bug_fix
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=4647 4647 扩容脚本去掉前置校验，直接执行



去掉 changeSet 的 preConditions（不加列宽不足才执行判断），
同长度 MODIFY 重复执行安全，已在 DEV 库实测通过。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->