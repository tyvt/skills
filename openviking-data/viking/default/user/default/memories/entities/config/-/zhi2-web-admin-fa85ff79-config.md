---
decision_id: -/zhi2-web-admin-fa85ff79-config
source_repo: 门户/zhi2-web-admin
commit_sha: fa85ff7908f5f99bd1075b245926c4e69fb100cc
created: 2026-11-09
dedup_key: config:cdf8e70af131ffd9
memory_type: config
---

# feat(portal): 二级页跳转（open/navigate）时展示整页骨架屏



首页点击进入二级页及下钻（navigate）时，PortalDialogHost 触发
整页骨架屏 PortalSkeleton，按板块类型渲染对应骨架变体；
直接刷新二级页不展示整页骨架屏，符合既有验收约束。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->