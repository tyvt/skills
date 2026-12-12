---
decision_id: -V3/zhi2-web-admin-9ea426a1-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9ea426a11034c625ab66e40f8d1d2ca27d105c8d
created: 2026-11-03
dedup_key: bug_fix:91d4b848f337b484
memory_type: bug_fix
---

# fix(prefund): 详情页内容超出时由表单区滚动，修正卡片被裁切无法查看(#1413 #1415)



styles/index.scss 的整页滚动规则用直接子级选择器
`:has(> .detail-from-container):has(> .collapse-container)`，而 Headline 渲染的
.collapse-container 位于 zs-form 内部（.detail-from-container 里），命中不了该规则，
detail-container 保持 overflow:hidden，卡片一多就被整体裁掉且没有任何滚动入口。
实测监管账户三卡片场景：末卡片 bottom=962 > 容器底 953，且不可滚动。

外层 detail-container 上设 overflow:auto 无效：全局规则把 .detail-from-container
设为 flex:0 1 auto，会收缩到容器高度内，外层 scrollHeight 恒等于 clientHeight
（实测 795 = 795），永不溢出。因此滚动须由 .detail-from-container 自身承担。

四个预售资金新详情页各加一段 scoped 覆盖，只作用于本页：
内容未超出时无滚动条、保持撑满；超出时表单区内滚。

监管协议页底部有 AgreementDetailsTable 直接子级，本已命中整页滚动，
仅补 scrollbar-gutter 防滚动条出现时宽度摆动，不重复接管。

未改全局 index.scss，未使用 window.innerHeight 计算高度。
新增 e2e/supervision/prefund-detail-scroll.spec.js 逐页断言
「溢出可滚到底且末卡片完整可见 / 不溢出不出现滚动条」。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->