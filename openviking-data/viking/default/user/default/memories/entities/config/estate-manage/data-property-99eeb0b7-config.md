---
decision_id: estate-manage/data-property-99eeb0b7-config
source_repo: estate-manage/data-property
commit_sha: 99eeb0b7acdb6ef3297d924f1d6a3d4d2f7be437
created: 2026-03-13
dedup_key: config:fdd97d1d5da2d9ea
memory_type: config
---

# refactor(project): 更新项目远程服务的降级工厂类



- 将导入的 RemoteBuildingFallbackFactory 替换为 RemoteProjectFallbackFactory
- 更新 Feign 客户端的 fallbackFactory 配置以使用正确的项目降级工厂
- 确保项目服务使用专门的降级处理机制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->