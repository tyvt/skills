- commit/rebase 先设 `GIT_EDITOR=true`。
- 禁止提交 `env/.env`、`public/version.json`；多子模块禁裸 `git status`。
- rebase 时 `public/version.json`（构建产物）需 `git checkout --` 丢弃，`.task-state/` 未跟踪目录需临时移出，否则报 unstaged changes。
- 子模块 gitlink 冲突用 `git update-index --cacheinfo "160000,<后代SHA>,zhi2-web-admin"` 取后代提交，不手改指针；rebase 用默认 autocrlf（加 `-c core.autocrlf=false` 会误报 unstaged）。
- 提交推送按 submodule-commit（子模块 + 父仓）分别进行。

<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "Git提交与rebase规范",
  "source_extraction_id": "2401aa133e1246b5a8ebd258ed8daaef",
  "version": 1,
  "memory_type": "preferences"
}
-->