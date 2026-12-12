---
decision_id: -C--3e651c04-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 3e651c047ddb4e611e1b25223272b30189d7e636
created: 2026-11-09
dedup_key: bug_fix:69bea0c4d51ca7b0
memory_type: bug_fix
---

# fix(home,mine): 首屏改用骨架屏，消除静态种子先于真实数据的闪烁



- 新增 Skeleton.vue 微光骨架块组件
- home/mine 以 loading=ref(usePortalApi()) 门控首屏：远端+已登录时先渲染骨架屏再填充真实数据，onShow 静默刷新不再触发骨架
- demo/设计稿预览模式仍直接展示静态种子，保留静态预览且不闪烁
- 构建通过（npm run build 退出码 0）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->