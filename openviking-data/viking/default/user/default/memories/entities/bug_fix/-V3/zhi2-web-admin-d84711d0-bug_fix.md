---
decision_id: -V3/zhi2-web-admin-d84711d0-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d84711d08db885a7ae71128d32a002e8cc9de464
created: 2026-12-10
dedup_key: bug_fix:e2895076da1fcba2
memory_type: bug_fix
---

# fix(priceFiling): 价格备案申请/变更列表区域筛选换用行政区划组件



手写 select 写死 320500 且需手动转换 region→regionCode，换用其他页面
统一的 region-select 后选项随 platformConfig.region 自适应，model 直发
regionCode 与后端契约一致；label 统一为「行政区划」。申请/变更/归档/审核
复用同一路由组件，同步生效。

Generated with [Devin](https://devin.ai)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->