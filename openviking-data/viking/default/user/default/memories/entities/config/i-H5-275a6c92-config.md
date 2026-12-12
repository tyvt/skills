---
decision_id: i-H5-275a6c92-config
source_repo: i淮安H5
commit_sha: 275a6c92a0c789baa84ff1347a216a9cf6551901
created: 2025-12-09
dedup_key: config:3b3297f1a66ca2e4
memory_type: config
---

# refactor: 优化脚本命令和运行模式判断逻辑



- 将 `development` 命令重命名为更简洁的 `dev`
- 移除冗余的 `build:h5` 命令
- 重构 vite 配置中的运行模式判断逻辑，使其更清晰
- 简化 base 配置，始终使用相对路径

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->