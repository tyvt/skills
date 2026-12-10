---
decision_id: -/zhi2-web-admin-ca7d0ab1
source_repo: 门户/zhi2-web-admin
commit_sha: ca7d0ab1d49dd0f0a57c9f34c9d27192e6f8401a
created: 2026-11-02
dedup_key: 1b56dab499ce1217
---

# fix(portal): 修复树形表格展开后高度固定不增加的问题



zs-table 固定行高（tableTr）下只按根级 data 计算可视行数，部门管理页懒加载树展开子节点后行数仍被算作 1-2 行，导致展开后依旧只显示两行。改为按 el-table treeData/lazyTreeNodeMap 递归统计实际渲染行数，并监听 expand-change 触发重算。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->