---
decision_id: -V3/zhi2-web-admin-4c4f7e8a
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 4c4f7e8aa8878d4b6337311b55a79e6d7705d81a
created: 2026-11-09
dedup_key: 9da189aba2c82fc3
---

# fix(zs-dialog): 限高弹窗滚动容器 overflow-y:scroll，消除户室编辑弹窗宽度抖动(禅道#6246)



根因：上次(#6246 v1)用 scrollbar-gutter:stable 预留滚动条槽位，但项目全局
src/styles/index.scss:46 自定义了 ::-webkit-scrollbar(width:8px、轨道/滑块透明)，
自定义滚动条下 scrollbar-gutter 预留行为在客户端旧内核/覆盖式滚动条模式会静默失效；
叠加 zs-dialog 的 ResizeObserver 限高循环，滚动条出现/消失反复挤压 8px 内容宽度，
表现为弹窗内部宽度抖动（GIF 像素证据：滑块 8px，内容右缘 x1405<->1397 反复移动）。

修复：applyScrollableBody 中限高滚动容器 overflow-y 由 auto 改为 scroll，
强制滚动条轨道常驻占位、内容盒宽度恒定，不依赖 scrollbar-gutter，所有 Chromium 内核
稳定生效；透明滚动条下空轨道不可见，视觉无损。仅影响限高/超高弹窗分支。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->