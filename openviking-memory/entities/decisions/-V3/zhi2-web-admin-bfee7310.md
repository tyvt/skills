---
decision_id: -V3/zhi2-web-admin-bfee7310
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: bfee73106c09155ea9bbe24d3b37912ccc2fb2f5
created: 2026-10-31
dedup_key: 35fe9265b243f126
---

# fix(layout): 顶栏目录菜单点击默认跳转首个子页面



修复禅道 #5978：从企业入网确认等页面点击顶栏「首页」时，多子菜单目录仅展开侧栏不跳转的问题。

新增 resolveTopNavDirectoryActivationPath，在唯一子菜单之外回退到侧栏第一个可访问叶子路由（如 /home/todo）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->