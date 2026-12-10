---
decision_id: estate-manage/data-property-f0526179
source_repo: estate-manage/data-property
commit_sha: f05261793e90e6fc494df0c2379af0024ab9cffe
created: 2026-02-04
dedup_key: a04333f0ca7eef9b
---

# feat(feeCustomTypeGrp): 添加结算方式过滤功能



- 引入 SettlementModeEnum 枚举类用于结算方式判断
- 在预算/决算校验流程中跳过结算方式为"不动用"的费用构成
- 优化循环变量名从 feeDtl 改为 feeCustomType 提高可读性
- 修复费用类型名称获取时的对象引用错误
- 修正成本金额获取时的对象引用错误


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->