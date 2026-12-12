---
decision_id: estate-manage/data-property-ab5ad0ba-bug_fix
source_repo: estate-manage/data-property
commit_sha: ab5ad0ba453ada71bad54874cea8e227170e0f77
created: 2026-06-15
dedup_key: bug_fix:addaee5ee58a7d6f
memory_type: bug_fix
---

# fix(menu): 更新设施设备相关菜单的权限字符



- 将公共设施设备模块的权限前缀从 'maintenance:' 替换为 'dataProperty:'
- 更新设施设备 (facility) 模块的所有权限字符
- 更新设施设备变更 (facilityChange) 模块的所有权限字符
- 更新设施设备分类 (facilityDefinition) 模块的所有权限字符
- 更新设施设备属性定义 (facilityFieldDefinition) 模块的权限字符
- 更新设施设备分摊范围 (facilityFundAllotRange) 模块的权限字符
- 更新分摊范围变更 (facilityFundAllotRangeChange) 模块的权限字符
- 更新标准维修项目 (standardItem) 模块的所有权限字符
- 更新标准维修项目分类 (standardItemType) 模块的所有权限字符

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->