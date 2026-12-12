---
decision_id: -/zhi2-web-admin-10e868a6-bug_fix
source_repo: 淮安物管/zhi2-web-admin
commit_sha: 10e868a64baaa68f58443b124ceb8fd4effb2e89
created: 2026-01-27
dedup_key: bug_fix:1e4596a0d3c5f89b
memory_type: bug_fix
---

# refactor(组件重构): 优化组件路径和逻辑，提升代码复用性



- 将多个重复组件移至公共目录，如rectificationDialog、ProjectContentTable等
- 重构DecisionRangeDialog组件，增加配置项提高灵活性
- 统一物业收费标准对话框为bidFeeStandardDialog，支持多种业务类型
- 删除冗余组件，如DepositTypeDialog、bidFeeStandardTableDialog等
- 修复组件引用路径，确保一致性
- 添加jscpd依赖用于代码重复检测

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->