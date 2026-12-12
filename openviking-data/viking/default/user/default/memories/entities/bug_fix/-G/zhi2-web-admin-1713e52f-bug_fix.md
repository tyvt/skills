---
decision_id: -G/zhi2-web-admin-1713e52f-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 1713e52f5298ca6ef3b364417654afac98782665
created: 2025-11-20
dedup_key: bug_fix:f8f6a91f49a1386a
memory_type: bug_fix
---

# fix(router): 修复登出逻辑中未处理Promise的问题



修复路由权限检查失败时的登出逻辑，确保正确处理store.dispatch返回的Promise。避免因调用undefined的catch方法导致的潜在错误。

refactor(property): 重构物业投标详情页面

1. 移除基本信息标题的重复显示
2. 删除拟定物业服务费用字段及相关验证
3. 新增物业收费标准表格组件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->