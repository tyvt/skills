---
decision_id: estate-manage/data-property-507c11e2-bug_fix
source_repo: estate-manage/data-property
commit_sha: 507c11e25bf7a6f8bf1ffa443fb237c7fe3b40e6
created: 2026-03-05
dedup_key: bug_fix:9c9dca720a458012
memory_type: bug_fix
---

# refactor(lock): 重构分布式锁工具类提升功能和可维护性



- 默认启用看门狗机制（leaseTime = -1）防止锁自动过期
- 支持自定义错误提示信息和等待时间配置
- 新增公平锁选项和锁key前缀管理功能
- 添加锁持有时长统计日志便于性能监控
- 新增失败回调支持和多参数锁key构建方法
- 优化异常处理和日志记录机制
- 统一锁释放逻辑并改进安全释放机制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->