
- 使用包装脚本 `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` 检查 ahead/behind；它会打印 `ahead=X behind=Y`。
- 切勿手动读取 `git rev-list --left-right --count` 的左右两列；审计 P3-14 曾误读 `0 1` 并执行了一次不必要的空 rebase。
- 编辑前和推送前各跑一次 ahead/behind 检查；当 behind>0 时，先运行 `git pull --rebase`（暂存脏的 `env/.env` 和 `public/version.json`）再继续。
- 状态/拉取使用 git-ab.mjs，不要自行拼装 `@{u}`、`head` 或 `tail` 命令。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "git_ab_check",
  "source_extraction_id": "a3756f2cbee84f7abe6f191c74f14efc",
  "version": 1,
  "memory_type": "preferences"
}
-->