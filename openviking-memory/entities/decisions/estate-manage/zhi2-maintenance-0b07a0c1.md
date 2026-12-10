---
decision_id: estate-manage/zhi2-maintenance-0b07a0c1
source_repo: estate-manage/zhi2-maintenance
commit_sha: 0b07a0c18f23bf8ce5782d6685d78cf2211bb7dd
created: 2026-04-27
dedup_key: 429f8f97c485926d
---

# refactor(database): 优化账户详情统计查询性能



- 将多表连接更新改为子查询方式
- 提高了总数量、总面积、总金额和建筑编号的计算效率
- 简化了SQL语句结构，提升可读性
- 保持了原有功能逻辑不变
- 减少了数据库锁等待时间


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->