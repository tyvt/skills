---
decision_id: -G/zhi2-web-admin-f78fdd58-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f78fdd58aa90c9445980d6b8c642d2c09ad5c927
created: 2026-10-29
dedup_key: bug_fix:c8f1d3eb083ae41c
memory_type: bug_fix
---

# fix(bank): 监管银行字段对齐后端命名 supervisionBankBranchName (task 2162)



- 后端 SYS_BANK_BRANCH / PUB_REGULATORY_AGREEMENT 仅有一列 SUPERVISION_BANK_BRANCH_NAME
- supervisionBankName 全量改名为 supervisionBankBranchName
- 删除前端自造的 supervisionBankId/Code 状态与提交，避免脏参数
- 开户行账户兜底同时兼容 row.supervisionBankName 旧数据

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->