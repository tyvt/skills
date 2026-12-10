---
decision_id: estate-manage/data-property-a7cc0f4c
source_repo: estate-manage/data-property
commit_sha: a7cc0f4cabbadca2bdc72e8433bf5c7b70afff98
created: 2026-01-21
dedup_key: 87c9e3c21973bd19
---

# refactor(fee): 重构费用相关实体类字段命名和业务逻辑



- 将 allocateMode 相关字段重命名为 paymentMode
- 更新数据库表字段映射注解从 ALLOCATE_MODE 相关改为 PAYMENT_MODE 相关
- 修复方法调用中的参数名错误 getFeeDtlObjId 改为 getFeeCustomTypeGrpObjId
- 修改费用分摊方式获取逻辑使用新的字段名 getPaymentMode
- 添加概算到预算的数据同步逻辑
- 修复动用金额计算逻辑当概算未设置动用金额时取总金额
- 更新成本设置逻辑从概算成本改为预算动用金额
- 修正VO类中的ID字段命名保持一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->