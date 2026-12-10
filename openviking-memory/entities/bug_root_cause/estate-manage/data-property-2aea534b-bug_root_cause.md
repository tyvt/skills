---
decision_id: estate-manage/data-property-2aea534b-bug_root_cause
source_repo: estate-manage/data-property
commit_sha: 2aea534bb45a548561ea45a4368f2577661ac89b
created: 2026-03-05
dedup_key: bug_root_cause:b73f263dc88eef5f
memory_type: bug_root_cause
changed_files: .../zhishu/maintenance/common/utils/RLockUtil.java
---

# feat(redis): 添加分布式锁工具类并移除维护模块中的重复实现



- 在 zhi2-common-redis 模块中新增 RLockUtil 分布式锁工具类
- 配置 Redisson 和 zhi2-common-core 依赖到 pom.xml
- 移除 zhi2-maintenance-server 中的重复 RLockUtil 实现
- 统一使用 common 模块的分布式锁工具类
- 提供多种锁获取方式：默认配置、自定义错误信息、全自定义配置等
- 支持公平锁、看门狗自动续期、失败回调等功能
- 实现安全的锁释放机制，防止死锁问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->