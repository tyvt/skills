---
decision_id: -/data-property-0ff67b31-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 0ff67b31e0ad24326bf77257d286b3f0465e6f7f
created: 2026-02-24
dedup_key: bug_fix:191cc963f437cf5c
memory_type: bug_fix
---

# refactor(feeCustomTypeGrp): 优化费用构成分组服务实现



- 添加日志记录功能用于跟踪预算和决算阶段初始化操作
- 注释掉预算阶段费用构成初始化方法调用，改由合同插入初始数据
- 为费用构成查询添加合同编号条件过滤
- 在不同业务类型下对费用构成进行条件查询区分预算和决算阶段
- 修复结算模式判断逻辑中的语法错误
- 移除多余的文档注释内容
- 在资金支取申请映射文件中添加结算模式条件限制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->