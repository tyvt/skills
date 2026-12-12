---
decision_id: -V3-27d0a9dc-bug_fix
source_repo: 苏州市房地产监测V3
commit_sha: 27d0a9dc080a43b58e66e84f0c1f826a00cd70dd
created: 2026-11-02
dedup_key: bug_fix:21e161d3ec18acdb
memory_type: bug_fix
source_issue: 6049
---

# chore: 更新子模块引用(fix bug6049 价格备案导入统一 UI)



价格备案申请楼幢导入改用全局 zs-import 组件，去掉原生 $alert 提示，
提示信息与其他模块保持一致。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->