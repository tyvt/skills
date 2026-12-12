---
decision_id: -/zhi2-web-admin-9b13fc9b-config
source_repo: 门户/zhi2-web-admin
commit_sha: 9b13fc9b3accca9dcba668486283652b5e29cbb6
created: 2026-10-29
dedup_key: config:8b9feb1b6e43b7e0
memory_type: config
---

# refactor(home): 移除不存在的后端接口 /portal/home/stats 及其前端死依赖



- 删除 getHomeStats API 与 e2e mock 路由
- 清理 homeDataMixin 的 stats data/computed/watch/fetchStats 方法及调用
- 移除 MOCK_STATS_BY_VARIANT/getMockStats/normalizeStatsFromApi（保留 img）
- 删除 HomeStatsBar/HomeStatCard/HomeDeveloperStatsRow 组件及模板引用
- 同步更新 portal-home-visual 断言与标题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->