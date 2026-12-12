---
decision_id: estate-manage-v3/data-property-086a1076-bug_fix
source_repo: estate-manage-v3/data-property
commit_sha: 086a1076e8081e53685d81862d4412c29b12179c
created: 2026-03-31
dedup_key: bug_fix:04e9edfa472c5e5f
memory_type: bug_fix
---

# fix(company): 恢复远程调用获取ComplexDto列表代码段



- 取消了对remoteComplexService.listByIds调用的注释
- 确保从远程服务正确获取并处理ComplexDto数据
- 修复了因注释导致的validComplexIds集合无法正确填充问题
- 保持代码逻辑完整性，提高数据处理正确性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->