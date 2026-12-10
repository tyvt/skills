---
decision_id: estate-manage/data-property-83cd2b70
source_repo: estate-manage/data-property
commit_sha: 83cd2b70cd281bd0dcd5c41eb341c2acd4bd6593
created: 2026-02-26
dedup_key: 71ee3aa8c44c6a16
---

# fix(allocation): 修复分摊性能测试中的随机面积计算问题



- 修改了@ApiOperation注释，将"一万户分摊性能测试"改为"分摊性能测试"
- 修复了actualarea字段的随机值计算，从Math.random()*10改为Math.random()*100 + 0.1
- 确保随机面积值不会为0，避免可能的除零错误


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->