---
decision_id: -V3/zhi2-web-admin-5065633b-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 5065633b206aaa0645a3b9d111c706422e9aff27
created: 2026-11-09
dedup_key: bug_root_cause:04dd6f08b31e7d51
memory_type: bug_root_cause
changed_files: src/components/zs-select/SingleSelect.vue
---

# fix(zs-select): 单选下拉定位完全回归 Element UI，彻底移除自定义 popper 重排修复维护户室时页面抖动 (禅道#6173)



根因：SingleSelect 保留的 applyPopperStyle 在每次展开时通过 rAF + $nextTick 调用
getMaxLayerZIndex()，后者用 querySelectorAll 遍历 .v-modal/.el-dialog__wrapper/
.el-select-dropdown/.el-popper 并逐个 getComputedStyle 强制同步布局；随后又在
Popper.js 之后手写 popper.style.width/minWidth/zIndex。与 Popper.js 自身定位互相覆盖，
且 z-index 取“当前最大层 +10”会基于上次抬高值继续放大形成反馈，展开下拉即抖动。

修复：删除 applyPopperStyle/getMaxLayerZIndex/queuePopperStyle/cancelQueuedPopperStyle
及 popperFrameId，仅保留 visible-change 事件透传，下拉定位/宽度/层级全部交给
Element UI / Popper.js 单一数据源。

验证：隔离 Playwright 复现——完全交由 Element UI 后 popper 宽度=选择框宽度、弹窗内下拉
z-index 高于遮罩，无坐标漂移、无掉帧；本文件 ESLint 退出码 0；npm run build 通过；
部署 8098 后应用启动冒烟正常（唯一报错为网关 8080 下线的 502，与本次改动无关）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->