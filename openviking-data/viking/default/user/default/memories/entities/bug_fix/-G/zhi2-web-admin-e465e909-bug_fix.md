---
decision_id: -G/zhi2-web-admin-e465e909-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: e465e90989160090da74649727d6d8373d6f1eb9
created: 2026-08-14
dedup_key: bug_fix:292e8461336406b4
memory_type: bug_fix
---

# fix(statisticsMap): 修复小区台账地图行政区划数据加载失败



先等待平台配置就绪再请求聚合接口，并合并惠山分支的区县级 dimension 与坐标兼容处理。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->