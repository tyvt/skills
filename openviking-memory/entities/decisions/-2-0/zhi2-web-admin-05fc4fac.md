---
decision_id: -2-0/zhi2-web-admin-05fc4fac
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 05fc4facf7acb9025959df85b9841d96906f347f
created: 2026-10-27
dedup_key: 3c3c1c575bd7a24d
---

# bug 5765 【无锡物管】变更记录：物业管理区域变更详情下单元数，房屋套数合计值不正确



楼幢范围底部合计只取 /property/complexChangeRange/page 的 summary，该接口未返回时保持默认 0，导致合计恒为 0。改为分页接口 summary 优先、缺失时回退变更单详情接口 /property/complexChange/{id} 的 totalUnit/totalHouse，并将 summary 默认值由 0 改为 undefined。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->