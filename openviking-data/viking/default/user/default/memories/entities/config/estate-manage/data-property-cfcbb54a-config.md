---
decision_id: estate-manage/data-property-cfcbb54a-config
source_repo: estate-manage/data-property
commit_sha: cfcbb54a7ce544d392804ffeb288c6f1a370cf15
created: 2026-05-09
dedup_key: config:14d51a99c57887a0
memory_type: config
---

# feat(building): 添加施工幢号字段支持



- 引入 TableField 注解支持数据库映射
- 新增 constructionNo 字段用于存储施工幢号信息
- 配置 Excel 导出功能支持施工幢号列
- 添加 Swagger API 文档注解说明施工幢号字段
- 完善 BuildingVo 数据传输对象结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->