---
decision_id: estate-manage/data-property-056d7c71-bug_fix
source_repo: estate-manage/data-property
commit_sha: 056d7c7111ba0c374f11c4ba40533269ae9e7cde
created: 2026-03-06
dedup_key: bug_fix:24183b32fdb3ad0d
memory_type: bug_fix
---

# refactor(account): 优化账户冻结服务的分布式锁实现



- 移除 MD5 哈希算法相关依赖和方法
- 将单锁逻辑替换为多锁批量处理机制
- 更新 RLockUtil 工具类以支持 MultiLock 释放操作
- 修改锁定键生成策略，直接使用账户ID拼接前缀
- 增强锁释放逻辑的安全性检查和异常处理
- 统一锁名称获取方式以兼容不同锁类型

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->