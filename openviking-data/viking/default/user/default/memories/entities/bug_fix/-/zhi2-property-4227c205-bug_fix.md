---
decision_id: -/zhi2-property-4227c205-bug_fix
source_repo: 苏住房后端/zhi2-property
commit_sha: 4227c2058f062edb401f033fc6b60e65621807b3
created: 2026-06-05
dedup_key: bug_fix:fad10f9f270c071f
memory_type: bug_fix
---

# feat(receiptVerification): 优化回单核销功能模块



- 移除重复的 Validated 注解导入
- 更新接口文档描述，统一使用"主表-"、"子表-"、"选单-"等前缀规范命名
- 修改可核销回单查询接口，支持按项目ID筛选监管账户
- 新增 SelectableBankReceiptDetailListDto 数据传输对象
- 重构回单核销明细基础信息初始化逻辑
- 添加项目无监管账户的错误码提示
- 优化银行回单明细转换为可选列表 DTO 的处理方法
- 修复收入类可核销账单分页接口路径错误
- 修复支出类可核销通知书分页接口路径错误
- 添加备注字段到回单核销保存 DTO 中

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->