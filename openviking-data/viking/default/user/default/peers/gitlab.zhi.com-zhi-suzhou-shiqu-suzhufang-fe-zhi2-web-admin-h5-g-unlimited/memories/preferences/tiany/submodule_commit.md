
- 遵循 submodule-commit 清单，不添加解释.
- 不手工构造 `@{u}`, `head`, or `tail`.
- 设置 `$env:GIT_EDITOR='true'`。.
- 对于 detached 主检出，先查看 worktree 快照，再在分支 worktree 中编辑并提交.
- 用 `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` 检查 ahead/behind，不手工读取 `git rev-list --left-right --count` 的列.
- 落后时先 stash 脏的 `env/.env` 和 `public/version.json` ，再 pull with rebase，然后编辑.
- 对编辑过的 Vue 文件，用 `../node_modules/eslint/bin/eslint.js <file> --ext .vue` 运行 ESLint.
- 使用 `<type>(scope): <desc>`.
- 用 `-q`, 保持 pull/push 输出紧凑，保留 stderr 与退出码，把长输出存入 `.task-state/git-<op>.log`.
- 父仓状态检查限定为 `git -C <parent> status --short <submodule>`.
- 提交后重新构建并验证 `version.json.gitHash == git rev-parse HEAD`.
- 推送前重跑 ahead/behind 包装脚本，落后则 pull with rebase，并通过取后代提交来解决子模块 gitlink 冲突，而不是手工改指针.
- 推送子模块后，把主检出对齐到已推送的 SHA，不在 detached 检出中编辑文件.
- 更新父仓的子模块指针、提交，父仓推送前先 fetch，落后则 rebase，并用 `git ls-remote origin <branch>`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "submodule_commit",
  "source_extraction_id": "e3594864c65e4d3ba73cce5fd91796f2",
  "version": 1,
  "memory_type": "preferences"
}
-->