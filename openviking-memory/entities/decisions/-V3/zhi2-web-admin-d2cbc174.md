---
decision_id: -V3/zhi2-web-admin-d2cbc174
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d2cbc1742a28c5fc4f54f7fa37fee63b0c189b93
created: 2026-11-06
dedup_key: 1acef67f746b5c8a
---

# fix(refresh): 自动整页刷新改为可见提示并保全页签 (bug 6285)

决策背景：命中决策信号 改为。

- 新增 utils/autoRefresh.js：刷新前显示全屏遮罩提示（不再无声白屏），并把已打开页签写入 sessionStorage
- version-check / permission(chunk 加载失败)：保留自动整页刷新语义，改走 reloadWithOverlay
- TagsView：自动刷新后校验路由仍存在再还原页签，普通刷新不受影响
- 背景：发版后未刷新的旧页面，点「维护」等首次路由跳转会静默整页刷新，页签与已填内容全部丢失

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->