---
decision_id: -/zhi2-maintenance-4b34d4dd-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 4b34d4dd16bb96c1ef87078efc8b1f149f46bae1
created: 2026-02-06
dedup_key: bug_fix:aa1cf320e7e62d02
memory_type: bug_fix
---

# feat(feeCustomTypeGrp): 新增三方费明细更新功能



- 在控制器中添加 updateTripartiteFee 接口用于更新三方费明细
- 在服务层接口中定义 updateTripartiteFee 方法
- 实现三方费明细更新的具体逻辑，包括查询费用构成、费用分组对象、维修申请等数据
- 添加了对三方费用明细的新增和更新操作支持
- 注释掉部分异常校验代码以调整业务逻辑
- 移除废弃的合同查询相关代码
- 重构费用分组对象处理逻辑，优化映射判断条件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->