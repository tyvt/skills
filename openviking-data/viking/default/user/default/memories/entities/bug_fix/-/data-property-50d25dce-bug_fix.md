---
decision_id: -/data-property-50d25dce-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 50d25dce7de67ad41375e1f090711c48a1da7da1
created: 2026-02-25
dedup_key: bug_fix:64631522353e5861
memory_type: bug_fix
---

# fix(feeCustomTypeGrp): 修复费用自定义类型查询中的空字符串条件问题



- 添加 org.apache.logging.log4j.util.Strings 依赖导入
- 在预算阶段查询中排除 ContractNoY 为空字符串的记录
- 在决算阶段查询中排除 ContractNoJ 为空字符串的记录
- 确保业务类型匹配时应用正确的非空和非空字符串条件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->