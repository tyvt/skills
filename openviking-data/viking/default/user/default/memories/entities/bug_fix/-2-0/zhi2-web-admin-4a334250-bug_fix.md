---
decision_id: -2-0/zhi2-web-admin-4a334250-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 4a3342506b3aedceb74cefd5b7e7c9c3d304ce6c
created: 2026-11-05
dedup_key: bug_fix:6b9efc838fa96ff2
memory_type: bug_fix
---

# fix(用户管理): 修复用户列表右侧区域不渲染（容器高度塌陷）



自定义左树+右列表两栏布局依赖 .list-container 固定高度；全局样式在 2801389aa
去掉了该高度（仅 :has(> .region-tree-layout) 保留），导致本页容器高度塌陷、
右侧列 height:100% 解析为 0，用户列表整体不显示。本页 scoped 补回
calc(100vh - 120px) 并 overflow:hidden。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->