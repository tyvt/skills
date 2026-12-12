---
decision_id: -/data-property-53b038a8-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 53b038a87abfda0530869845272ec4b1d17387cf
created: 2026-09-10
dedup_key: bug_fix:e2065c817d00b384
memory_type: bug_fix
---

# fix(companyRegister): 防止重复提交及修复短信状态更新逻辑



- 在编辑并提交审核接口添加防重复提交注解，防止并发重复发起审批流
- 通过分布式锁对单据ID进行加锁，避免重复提交
- 修改短信发送状态更新逻辑，创建更新对象统一更新状态字段
- 修正异常处理时短信状态设置，确保更新正确字段
- 提高代码健壮性，避免修改错误的实体对象数据

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->