---
decision_id: estate-manage/data-property-b23362aa
source_repo: estate-manage/data-property
commit_sha: b23362aab3923485dcc3f54b21b63518c3ddbae5
created: 2026-01-30
dedup_key: eda1bee1cf8064eb
---

# refactor(feeCustomType): 修改公司记录ID字段类型并优化数据转换逻辑



- 将FeeCustomType实体中的companyRecordIdY和companyRecordIdJ字段从String类型改为Long类型
- 移除ServiceImpl中冗余的字符串转长整型转换代码
- 直接设置公司记录ID值，简化数据映射逻辑
- 消除异常捕获和空值处理的复杂性，提高代码可读性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->