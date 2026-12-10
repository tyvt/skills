---
audit_status: valid
last_checked: 2026-11-26T15:22:50+08:00
verdict_note: 通用 git 原理记忆：嵌套 worktree 的 submodule 拥有独立 object store 属实且描述自洽；无项目文件锚点，但属原理性记忆且无反证。
---
# Worktree Submodule Object Store 隔离
父仓库 worktree 内的嵌套 submodule worktree 会保留自己独立的 object store，因此抓取到主 submodule 的 commit 对它不可见。

## 根因
- 父仓库 worktree 中带有嵌套的 zhi2-web-admin submodule worktree，会使该 submodule worktree 拥有自己独立的 object store。
- 当 worktree submodule 的 object store 中缺少其 gitlink commit（例如 2eb1e3ba）时，在该 worktree 中执行 `git submodule update --init` 会失败。
- 将 gitlink commit 抓取到主 submodule 的 object store 中，并不会使其对 worktree submodule 可见。

## 修复流程
- 直接将 gitlink commit 抓取到 worktree submodule（例如 `git -C <wt>/zhi2-web-admin fetch origin <sha>`），然后执行 `git -C <wt>/zhi2-web-admin reset --hard <sha>`。
- 当 worktree submodule 位于该 gitlink commit 后，其源文件就会出现并可编辑。

## 验证
- 在 2026-11-09 的会话中确认：通过直接 fetch 和 reset，worktree submodule 到达 gitlink commit 2eb1e3ba，并且目标文件存在。
- 这种隔离不同于 core.worktree 配置错误和 flat-worktree 创建缺陷。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "worktree_objectstore_isolation",
  "source_extraction_id": "3bc7fb93fafe405ca87bbea0c9b32071",
  "version": 1,
  "memory_type": "entities"
}
-->