---
decision_id: estate-manage/data-property-08c9c194
source_repo: estate-manage/data-property
commit_sha: 08c9c19461069ff366d3ae50244bb44443775410
created: 2026-02-05
dedup_key: 7d79a0cbedecf767
---

# fix(mapper): 修改资金提现申请查询的表连接方式



- 将 FEE_CUSTOM_TYPE 表的 LEFT JOIN 改为 INNER JOIN
- 确保只返回存在费用自定义类型的数据记录
- 修复因左连接导致的空值数据问题


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->