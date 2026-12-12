---
decision_id: -G/zhi2-web-admin-09f092ae-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 09f092ae363741801291fa1c0bb30b4c6bdf85b6
created: 2026-10-26
dedup_key: bug_fix:6ca1fa616b2ac292
memory_type: bug_fix
---

# fix(table): 固定列补白色底色，修复表体内容穿透 (#1375)



右侧固定层（业务状态等）单元格背景此前写成 var(--bg-color)，但该变量只在未被引入的
variables.scss 中定义，运行时取不到值会让整条 background-color 失效并回退为
transparent，于是横向滚动时表体内容从固定层透出。改用实色 #ffffff。

同步修正合计行/固定底栏单元格与 fixed-right-patch 的同类隐患。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->