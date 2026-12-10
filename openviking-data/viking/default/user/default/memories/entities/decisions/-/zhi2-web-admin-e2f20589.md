---
decision_id: -/zhi2-web-admin-e2f20589
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: e2f20589f82f274eb9d07f8bd6ffa25ba0d7b5ee
created: 2026-10-16
dedup_key: 2c850d3b05098a27
---

# fix(multiply): 修正主单顶部统计数据来源逻辑



- 主单顶部“总权数 / 总户数 / 总面积”改为从统计接口获取
- 当统计接口未返回数据时，保留详情接口的原始值
- 避免因无数据导致已存储的总户数和总面积被清空
- 保持与 V2.6.1 详情页数据获取逻辑一致

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->