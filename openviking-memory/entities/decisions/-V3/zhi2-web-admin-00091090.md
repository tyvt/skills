---
decision_id: -V3/zhi2-web-admin-00091090
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 000910905f57fb6d54e9e55569f11aaca75457ff
created: 2026-10-29
dedup_key: 7c05376553cbad73
---

# feat(projectRecord): 查看态(formMode=view)也显示宗地/证书新增删除入口



- 宗地：工具栏与多选列改为 bizState=='0' || readonly，view 态可见新增/删除
- 宗地：覆盖 isSelectable / disableButton，view 态已备案(bizState!=0)行仍可勾选与操作
- 证书：工具栏常显，新增/编辑入口在 view 态保留；移除无用 readonly prop
- detail.vue 不再向证书组件传 readonly

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->