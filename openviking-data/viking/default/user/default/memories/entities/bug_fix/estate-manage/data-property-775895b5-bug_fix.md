---
decision_id: estate-manage/data-property-775895b5-bug_fix
source_repo: estate-manage/data-property
commit_sha: 775895b509d4ff62ece9d9e72d08df16d0dd9c1c
created: 2026-08-14
dedup_key: bug_fix:76cb2ef70d635e41
memory_type: bug_fix
---

# fix(houseImport): 修复房屋坐落字段映射问题



- 添加 TableField 注解的 exist 属性设置为 false
- 解决 position 字段在数据库表中不存在的映射异常
- 确保 Excel 导入功能正常工作

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->