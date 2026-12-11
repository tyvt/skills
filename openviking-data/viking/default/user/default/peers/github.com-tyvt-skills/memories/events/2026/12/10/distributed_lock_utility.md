# 摘要
于 2026-03-05, commit 2aea534bb45a548561ea45a4368f2577661ac89b in repository estate-manage/data-property was recorded as decision_id estate-manage/data-property-2aea534b-bug_root_cause with dedup_key bug_root_cause:b73f263dc88eef5f. The change, titled "feat(redis): Add distributed lock utility class and remove duplicate implementation in the maintenance module", listed changed file .../zhishu/maintenance/common/utils/RLockUtil.java. It added RLockUtil to zhi2-common-redis, configured Redisson and zhi2-common-core dependencies in pom.xml, removed the duplicate RLockUtil from zhi2-maintenance-server, unified use of the common module utility, and provided default, custom-error-message, and fully custom lock acquisition options. It supports fair locks, watchdog automatic renewal, failure callbacks, and safe lock release to prevent deadlocks.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: === viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md ===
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
- 实现安全的锁释放机制，防止死锁问题...


<!-- MEMORY_FIELDS
{
  "event_name": "distributed_lock_utility",
  "goal": "Record distributed lock utility commit",
  "summary": "On 2026-03-05, commit 2aea534bb45a548561ea45a4368f2577661ac89b in repository estate-manage/data-property was recorded as decision_id estate-manage/data-property-2aea534b-bug_root_cause with dedup_key bug_root_cause:b73f263dc88eef5f. The change, titled \"feat(redis): Add distributed lock utility class and remove duplicate implementation in the maintenance module\", listed changed file .../zhishu/maintenance/common/utils/RLockUtil.java. It added RLockUtil to zhi2-common-redis, configured Redisson and zhi2-common-core dependencies in pom.xml, removed the duplicate RLockUtil from zhi2-maintenance-server, unified use of the common module utility, and provided default, custom-error-message, and fully custom lock acquisition options. It supports fair locks, watchdog automatic renewal, failure callbacks, and safe lock release to prevent deadlocks.",
  "ranges": "0-5",
  "source_extraction_id": "974fcc05cd9743458db00175cf8aaba2",
  "version": 1,
  "memory_type": "events"
}
-->