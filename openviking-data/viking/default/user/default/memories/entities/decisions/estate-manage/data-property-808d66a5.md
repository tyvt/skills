---
decision_id: estate-manage/data-property-808d66a5
source_repo: estate-manage/data-property
commit_sha: 808d66a53321970484aa9cb245b86499aeafccfb
created: 2026-01-27
dedup_key: b5a1ad84143f4dcd
---

# refactor(accountFrozen): 调整批量更新方法参数类型



- 引入新的 AccountFrozenChange 领域对象用于冻结金额变更
- 将 batchUpdate 方法参数从 List<TMfAccount> 修改为 List<AccountFrozenChange>
- 更新 unfreezeByShareScopes 和 freezeByShareScopes 方法返回类型
- 修改 buildAccountUpdatesByShareScopes 私有方法的返回类型
- 使用 frozenDelta 字段替代 accountFrozenAmount 字段进行金额计算

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->