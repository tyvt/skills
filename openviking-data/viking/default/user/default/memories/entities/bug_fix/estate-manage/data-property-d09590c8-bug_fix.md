---
decision_id: estate-manage/data-property-d09590c8-bug_fix
source_repo: estate-manage/data-property
commit_sha: d09590c867cc4812f9be5ef8adf84c1345c921c7
created: 2026-02-02
dedup_key: bug_fix:3b9d2fb9a508354a
memory_type: bug_fix
---

# feat(allocation): 添加维修申请排序和三方费用分摊金额校验



- 在维修申请处理中按ID升序排列确保处理顺序一致
- 为维修申请参数添加正确的对齐格式注释
- 在资金提取范围处理后添加分摊清册和账户更新注释
- 调整分摊金额一致性校验方法参数注释格式
- 新增三方费用分摊中分组金额与对象动用金额合计一致性校验
- 验证分组总金额与分摊金额汇总的一致性并抛出异常

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->