---
decision_id: -/zhi2-property-5f5071d5-bug_fix
source_repo: 苏住房后端/zhi2-property
commit_sha: 5f5071d596b45ff2198bff8ee84b2f0a0d1b068b
created: 2026-06-17
dedup_key: bug_fix:5d282b9865e2dad1
memory_type: bug_fix
---

# feat(receipt): 实现银行回单核销功能并优化查询逻辑



- 在银行回单申请服务中添加监管账户名称和部门ID设置逻辑
- 新增监管账户余额不足的错误码定义
- 实现回单核销时的余额校验机制，防止超余额核销
- 修复多个DTO类中的多余空行问题
- 更新回单查询DTO中的字段名称从keyword到keyWord
- 添加借贷方向和核销状态查询参数支持
- 优化回单选择列表的查询条件构建逻辑
- 调整资金分配通知查询中的关键词匹配字段
- 更新数据库变更日志文件引用路径

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->